# Pruebas del generador de tableros

Se probó `BoardFuzzer.fuzz()` de la revisión `5dfa3b6`, con Python 3.12.3 y OpenJDK 21.0.13.1. La campaña tiene dos partes: validar las cadenas que arma la gramática y cargar otras cadenas en la CLI de Java para jugar partidas.

En una prueba de borde, el fuzzer de Python generó un tablero de 2×2 con cuatro fichas de `536870912` (2²⁹). Al mover a la izquierda, las dos fusiones debían sumar `2147483648` puntos y desbordaban el puntaje. Después de cambiar el puntaje de `int` a `long`, repetimos la jugada y obtuvimos el valor esperado. El caso y el arreglo quedaron registrados como error 4 en [errores-fuzzer.md](errores-fuzzer.md).

## Probar la gramática desde la terminal

Desde la raíz del proyecto, compilar una vez con `mvn -q compile`. Para jugar 100 tableros de 4×4 generados al azar y ver el resumen:

```bash
PYTHONPATH=src/main/python python3 -m fuzzer --trials 100 --cell 0 2 536870912 --move a > fichas-grandes.log
tail -4 fichas-grandes.log
```

En cada celda la gramática sortea uno de esos tres valores. Mover siempre a la izquierda permite concentrar la prueba en las fusiones. El archivo contiene el tablero y el resultado de cada partida. Con un solo valor en `--cell`, todas las fichas iniciales toman ese valor, como en el caso de 2×2 que se reproduce más abajo.

Con esta configuración se probaron dos lotes aleatorios independientes. En la revisión anterior, 40 de 100 partidas terminaron con `AssertionError`. Con el arreglo pasaron las 100. El caso fijo de 2×2 permite comparar ambas versiones con exactamente la misma entrada.

## Generación sin ejecutar Java

Por cada semilla (2048 a 2052), se usaron estos tamaños y cantidades:

| Lado | Tableros por semilla |
| ---: | ---: |
| 1 | 50.000 |
| 2 | 50.000 |
| 4 | 100.000 |
| 8 | 50.000 |
| 16 | 20.000 |
| 32 | 5.000 |
| 128 | 100 |

Para cada tablero se comprobó que tenía la cantidad esperada de filas y celdas, que cada valor era cero o potencia de dos y que pertenecía al conjunto de once valores del generador. Tableros significa entradas generadas, incluidas las repeticiones. Por ejemplo, para 1×1 hay solo once tableros posibles.

**Resultado.** 1.375.500 tableros generados, 84.642.000 celdas, cero rechazos del validador. En cada combinación de tamaño y semilla aparecieron los once valores permitidos. Los cinco lotes tardaron 130 segundos en total.

| Semilla | Segundos | SHA-256 de los tableros generados, en orden |
| ---: | ---: | --- |
| 2048 | 26,2 | `7b0a87318c2e43f158f8416eda33fd0fc3cc55f6ec2912245bec19a7e026057c` |
| 2049 | 25,9 | `d1716ddac44f2ad496a5ab7039f84d67e8a15c6d2a65fa88741d7bc53d8256d1` |
| 2050 | 26,0 | `b9862a30dfbbc91608a9c35b1f194ccc1269e860175998359a6c6c95d846acab` |
| 2051 | 25,6 | `e033da99cd10d5f7b4dacec4dac38be06ca0bf28ddd6ec81d5aa1efb0ee860fd` |
| 2052 | 26,3 | `7581a7512a041c1af4a21900575bc97e651f75bf2c3f730ca0ac449cf9b6bd97` |

<details>
<summary>Repetir la validación y comparar las cinco huellas</summary>

Desde la raíz del proyecto, con Python 3.12.3:

```bash
PYTHONPATH=src/main/python python3 - <<'PYTHON'
import hashlib
import random
from fuzzer.generators import BoardFuzzer
from fuzzer.mutation import is_valid_board

lotes = [(1, 50000), (2, 50000), (4, 100000), (8, 50000),
         (16, 20000), (32, 5000), (128, 100)]
for semilla in range(2048, 2053):
    random.seed(semilla)
    firma = hashlib.sha256()
    for lado, cantidad in lotes:
        generador = BoardFuzzer(lado)
        permitidos = set(generador.CELL_VALUES)
        vistos = set()
        for _ in range(cantidad):
            tablero = generador.fuzz()
            assert is_valid_board(tablero, lado), tablero
            valores = set(tablero.replace(";", ",").split(","))
            assert valores <= permitidos, tablero
            vistos.update(valores)
            firma.update((tablero + "\n").encode())
        assert vistos == permitidos
    print(semilla, firma.hexdigest(), flush=True)
PYTHON
```

</details>

## Partidas en Java

Se generaron entradas con la semilla 4096. Cada entrada incluye el tablero, de 10 a 50 movimientos y la orden de salir. El arnés ejecuta una JVM por partida con aserciones activadas y un límite de 10 segundos. Además del estado del proceso, la campaña revisa si Java rechazó el tablero con `Invalid board` y si imprimió el puntaje final. El juego puede terminar antes de consumir todos los movimientos.

**Resultado.** 1.500 de 1.500 partidas aceptadas y terminadas en 245,1 segundos. Fueron 300 partidas por tamaño (1×1, 2×2, 4×4, 8×8 y 16×16). Cero rechazos, excepciones o timeouts con los valores habituales de 0 a 1024.

La semilla reproduce los tableros y comandos enviados desde Python. Las fichas que aparecen durante el juego dependen de `Math.random()` en Java. Esta campaña comprueba generación, aceptación y cierre de las partidas. No compara cada movimiento con otra implementación del 2048.

Para repetir las entradas de las 1.500 partidas, compilar con `mvn -q compile` y ejecutar este bloque. Se usa una sola semilla para toda la secuencia de tamaños. El resumen de cada lote debe indicar 300 partidas.

```bash
PYTHONPATH=src/main/python python3 - <<'PYTHON' > partidas-1500.log
import random
from fuzzer.trials import fuzz_boards

random.seed(4096)
for lado in (1, 2, 4, 8, 16):
    print("Lado:", lado)
    fuzz_boards(size=lado, trials=300)
PYTHON
grep -E '^Lado:|^  (PASS|FAIL|UNRESOLVED)' partidas-1500.log
```

## Desbordamiento del puntaje

En una prueba adicional se configuró el generador de 2×2 con un único valor permitido, 536870912 (2²⁹). Es un valor admitido por el juego y está en el rango que usa el generador de partidas manuales. El tablero quedó con las cuatro fichas iguales. Al mover a la izquierda, cada fila aporta 1073741824 puntos. La suma esperada es 2147483648.

| Prueba tras mover a la izquierda | Resultado |
| --- | --- |
| Cuatro fichas de 2²⁸, con y sin aserciones | Puntaje correcto de 1073741824 |
| Cuatro fichas de 2²⁹, con aserciones | Java termina con `AssertionError` en `Board.setCell`, llamado desde `Board.move` |
| Mismo tablero, sin aserciones | La partida continúa con puntaje **−2147483648** |

También se reprodujo en 4×4 con las cuatro fichas grandes en la primera fila y ceros en el resto. La primera jugada a la izquierda produjo la misma excepción con aserciones y el mismo puntaje negativo sin ellas.

La suma `score += mergedCell.getValue()` supera el máximo de un `int`. Las dos fichas resultantes sí caben individualmente. El tablero inicial es válido y el fallo está en el cálculo del puntaje. **Corrección.** El campo `Board.score` y el retorno de `getScore()` pasaron de `int` a `long`. De esa forma las fusiones acumulan el puntaje en 64 bits desde la primera suma.

**Verificación posterior.** Se repitió el movimiento a la izquierda en los mismos tableros 2×2 y 4×4, con `-ea` y con `-da`. Las cuatro partidas terminaron con código 0 y mostraron `Final score: 2147483648`. Se agregó la prueba automática `BoardTest.scoreCanExceedIntegerMaxValue` para el tablero 2×2. La suite Maven también pasó en una compilación desde cero (sin fallos ni errores). Los totales de la campaña anterior corresponden a la revisión previa al arreglo.

## Correr partidas con el fuzzer del proyecto

Desde la raíz del 2048, este comando genera 1.000 tableros de 4×4 y los juega en Java. Guarda la salida completa y muestra el resumen al terminar.

```bash
mvn -q compile &&
PYTHONPATH=src/main/python python3 -m fuzzer --trials 1000 > corrida-fuzzer.log &&
tail -4 corrida-fuzzer.log
```

En el modo de tableros, sin `--trials` se ejecutan 20 partidas. Leé el resumen: el proceso puede salir con código cero aunque haya partidas marcadas como FAIL o UNRESOLVED. Los conteos de generación por tamaño y las huellas del informe pertenecen a la campaña histórica de validación en Python.

Para repetir el caso de puntaje después de compilar:

```bash
printf 'Y\n2\n536870912,536870912;536870912,536870912\na\nq\n' |
    java -ea -cp target/classes ar.edu.unrc.game2048.MainCLI
```

Con el arreglo, tanto `-ea` como `-da` deben mostrar el mismo puntaje positivo.

## Demostrar el arreglo con el mismo fuzzer

`--trials` controla la cantidad de partidas. Para probar tableros más grandes se puede usar, por ejemplo, `--size 32`. Para reproducir el desbordamiento usamos un tablero chico y fichas grandes. Con `--cell 536870912` la gramática genera cuatro fichas de ese valor en un tablero de lado 2. Con `--move a` el arnés mueve a la izquierda una vez y sale.

Desde la raíz del 2048, preparar el caso y ejecutarlo contra la versión corregida:

```bash
export PYTHONPATH="$PWD/src/main/python"
caso=(--trials 1 --size 2 --cell 536870912 --move a)
mvn -q compile && python3 -m fuzzer "${caso[@]}"
```

Salida comprobada: `Input : 536870912,536870912;536870912,536870912`, `PASS` y `Final score: 2147483648`.

Para comparar con el juego anterior, ejecutar en la misma terminal Bash. Se compila la revisión histórica en un directorio temporal y se usa el mismo fuzzer:

```bash
demo=$(mktemp -d)
git archive 5dfa3b6 src/main/java | tar -x -C "$demo"
mkdir -p "$demo/target/classes"
find "$demo/src/main/java" -name '*.java' -print0 |
    xargs -0 javac -cp lib/randoop-all-4.3.4.jar -d "$demo/target/classes" &&
    (cd "$demo" && python3 -m fuzzer "${caso[@]}")
```

Salida comprobada con el mismo tablero: `FAIL` y `java.lang.AssertionError`. Las dos fusiones dan fichas de 1073741824 cada una. Al sumar la segunda, el puntaje supera el máximo del antiguo campo `int`.

## Verificación con la CLI actual

El 11 de diciembre de 2026 se recalcularon las cinco huellas de generación y todas coincidieron con la tabla. Con el puntaje corregido, la campaña con semilla 4096 volvió a dar 300/300 PASS en cada uno de los cinco tamaños. Una corrida aparte con `python3 -m fuzzer --trials 1000` dio 1000/1000 PASS en 4×4. Ninguna de las dos registró FAIL ni UNRESOLVED. El caso dirigido de puntaje dio FAIL en la revisión anterior y PASS con el arreglo. La compilación limpia ejecutó 210 pruebas Maven, todas aprobadas.
