#!/bin/bash
# runEvosuite.sh: genera los tests de EvoSuite para Cell y Board y corre la suite.
#
# EvoSuite 1.0.6 solo corre sobre un JDK 8 (necesita lib/tools.jar: un JRE no alcanza).
# Maven y los tests corren con el Java por defecto del sistema (17+).
# Uso: JAVA8_HOME=/ruta/al/jdk8 bash scripts-configs/runEvosuite.sh [variante]
#
# Variantes (para comparar técnicas; todas generan sobre una copia en target/):
#   completa                    repOK() + DeterministicRandom (por defecto)
#   sin-determinismo            repOK(), con azar de Math.random()
#   sin-repok-sin-determinismo  sin repOK(), con azar de Math.random()
# En las variantes sin determinismo es esperable que fallen tests (son inestables).

# Si falla cualquier paso, el script se detiene.
set -eo pipefail

# Todas las rutas son relativas a la raíz del repo, se lo llame desde donde se lo llame.
cd "$(dirname "$0")/.."

EVOSUITE_JAR="evosuite-1.0.6.jar"
EVOSUITE_URL="https://github.com/EvoSuite/evosuite/releases/download/v1.0.6/evosuite-1.0.6.jar"
TARGET_CLASSES="ar.edu.unrc.game2048.Cell ar.edu.unrc.game2048.Board"
SEARCH_BUDGET=60      # segundos de búsqueda por clase
TEST_TIMEOUT=60000    # milisegundos por test generado (EvoSuite escribe 4000)
ASSERTION_TIMEOUT=600 # segundos para generar aserciones (EvoSuite usa 60 y no alcanza sin determinismo)

VARIANTE="${1:-completa}"
case "$VARIANTE" in
  completa|sin-determinismo|sin-repok-sin-determinismo) ;;
  *) echo "Variante desconocida: $VARIANTE" >&2; exit 1 ;;
esac

if [ -z "$JAVA8_HOME" ] || [ ! -f "$JAVA8_HOME/lib/tools.jar" ]; then
    echo "Definí JAVA8_HOME apuntando a un JDK 8 (tiene que tener lib/tools.jar)." >&2
    exit 1
fi

# Descargar EvoSuite si no está
if [ ! -f "$EVOSUITE_JAR" ]; then
    echo "Downloading EvoSuite..."
    curl -fL -o "$EVOSUITE_JAR" "$EVOSUITE_URL" || wget -O "$EVOSUITE_JAR" "$EVOSUITE_URL"
fi

# Compilar el proyecto (a bytecode Java 8, ver maven.compiler.release en el pom)
mvn clean compile

# ---------------------------------------------------------------------------
# Copia del código solo para generar
#
# A diferencia de Randoop (que tiene los archivos randoop-omit-*), EvoSuite no tiene
# forma de decirle qué constructores no usar: elige cualquiera que sea público. Con
# Board(), Board(int) o MathRandom usa Math.random() en vez de DeterministicRandom, y
# como generamos sin el runtime de EvoSuite (no funciona con Java 17+), esos tests no
# compilan o fallan de forma intermitente.
#
# Por eso EvoSuite genera sobre una copia en target/ en la que se quita todo lo que
# usa azar. Así, la única implementación de IRandom que le queda es DeterministicRandom.
# El código de src/ no se modifica, y los tests generados corren contra el código real.
#
# Se quita de la copia (variante completa):
#   - Board() y Board(int)        crean un MathRandom
#   - Board(int, String)          crea un MathRandom (lo cubren los tests manuales)
#   - MathRandom                  la implementación basada en Math.random()
#   - MainCLI                     usa Board(); no es una clase a testear
#
# En las variantes sin determinismo ocurre al revés: se ocultan los constructores que
# reciben el generador y se quita DeterministicRandom.
# ---------------------------------------------------------------------------
WORK="target/evosuite"
mkdir -p "$WORK/classes"
cp -r src/main/java "$WORK/src"

BOARD="$WORK/src/ar/edu/unrc/game2048/Board.java"
CELL="$WORK/src/ar/edu/unrc/game2048/Cell.java"
rm -f "$WORK/src/ar/edu/unrc/game2048/MainCLI.java"

if [ "$VARIANTE" = "completa" ]; then
    # Cada reemplazo borra desde la firma hasta la primera llave de cierre con 4 espacios
    # (el final del constructor). Si alguno no coincide, se aborta en vez de generar mal.
    perl -0777 -i -e '
        $_ = <>;
        s/^import [\w.]*\.MathRandom;\r?\n//m                       or die "no se encontro el import de MathRandom\n";
        s/\n    public Board\(\) \{.*?\n    \}//s                    or die "no se encontro Board()\n";
        s/\n    public Board\(int size\) \{.*?\n    \}//s            or die "no se encontro Board(int)\n";
        s/\n    public Board\(int size, String setup\) ?\{.*?\n    \}//s or die "no se encontro Board(int, String)\n";
        print;
    ' "$BOARD"
    rm -f "$WORK/src/ar/edu/unrc/game2048/RandomNumGeneration/MathRandom.java"
else
    # Los constructores con IRandom pasan a ser privados (los siguen usando Board() y Board(int)).
    perl -0777 -i -e '
        $_ = <>;
        s/public Board\(IRandom /private Board(IRandom /                    or die "no se encontro Board(IRandom)\n";
        s/public Board\(int size, IRandom /private Board(int size, IRandom / or die "no se encontro Board(int, IRandom)\n";
        print;
    ' "$BOARD"
    rm -f "$WORK/src/ar/edu/unrc/game2048/RandomNumGeneration/DeterministicRandom.java"
fi

if [ "$VARIANTE" = "sin-repok-sin-determinismo" ]; then
    # Quitar repOK() y sus llamadas, para que EvoSuite no pueda usarlo.
    for FILE in "$BOARD" "$CELL"; do
        perl -0777 -i -e '
            $_ = <>;
            s/[ \t]*\@CheckRep[ \t]*\r?\n    public boolean repOK\(\) \{.*?\n    \}//s or die "no se encontro repOK()\n";
            s/^[ \t]*assert repOK\(\);[ \t]*\r?\n//mg;
            print;
        ' "$FILE"
    done
fi

# El jar de Randoop hace falta porque Cell y Board usan la anotación @CheckRep.
"$JAVA8_HOME/bin/javac" -encoding UTF-8 -cp lib/randoop-all-4.3.4.jar -d "$WORK/classes" \
    $(find "$WORK/src" -name '*.java')

# ---------------------------------------------------------------------------
# Generación
#
#   -Dno_runtime_dependency=true   tests JUnit 4 comunes, sin la librería de EvoSuite.
#   -Dmock_if_no_generator=false   sin mocks: cuando no sabe construir un objeto, EvoSuite
#                                  usa un mock que necesita su librería y no compila.
#
# repOK() no necesita ninguna opción: es un método público, y EvoSuite lo llama y
# guarda su resultado en aserciones.
# JAVA_HOME también se fija para que los procesos que lanza EvoSuite usen el JDK 8.
# ---------------------------------------------------------------------------
for CLASS in $TARGET_CLASSES; do
    echo "Generating EvoSuite tests for $CLASS..."
    LOG="$WORK/${CLASS##*.}.log"
    JAVA_HOME="$JAVA8_HOME" "$JAVA8_HOME/bin/java" -jar "$EVOSUITE_JAR" \
        -projectCP "$(pwd)/$WORK/classes" -class "$CLASS" \
        -Dsearch_budget=$SEARCH_BUDGET -Dassertion_timeout=$ASSERTION_TIMEOUT -Dtest_dir=src/test/java \
        -Dno_runtime_dependency=true -Dmock_if_no_generator=false 2>&1 | tee "$LOG"

    # La generación de aserciones tiene un tiempo máximo (el de EvoSuite por defecto).
    # Si lo alcanza, los tests quedan casi sin aserciones: conviene volver a correr.
    if grep -q "Reached maximum time to generate assertions" "$LOG"; then
        ASSERTIONS_CUT="$ASSERTIONS_CUT ${CLASS##*.}"
    fi

    # Algunos tests crean tableros de 2048x2048 o más y tardan más de los 4 s que
    # EvoSuite les pone. No están mal: se les sube el límite.
    TEST_FILE="src/test/java/$(echo "$CLASS" | tr . /)_ESTest.java"
    perl -pi -e "s/\@Test\(timeout = 4000\)/\@Test(timeout = $TEST_TIMEOUT)/" "$TEST_FILE"

    # Sin determinismo, EvoSuite puede referirse a su librería para fijar el azar
    # (org.evosuite.runtime.Random), que no usamos: se quita para que compilen.
    perl -pi -e 's/^import org\.evosuite\.runtime\.Random;\r?\n//; s/^[ \t]*Random\.setNextRandom\([^)]*\);\r?\n//' "$TEST_FILE"
done

# Correr toda la suite contra el código real
if [ "$VARIANTE" = "completa" ]; then
    mvn test
else
    mvn test || echo "AVISO: hay tests que fallan. Sin determinismo es esperable: marcarlos con @Ignore." >&2
fi

if [ -n "$ASSERTIONS_CUT" ]; then
    echo "AVISO: EvoSuite cortó la generación de aserciones en:$ASSERTIONS_CUT. Conviene volver a correr el script." >&2
fi
