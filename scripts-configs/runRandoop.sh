#!/bin/bash
# Uso: bash scripts-configs/runRandoop.sh             (con repOK() como contrato)
#      bash scripts-configs/runRandoop.sh sin-repok   (sin contrato y sin llamar a repOK())
set -e

mvn clean compile
rm -rf src/test/java/randoopTests

CP_SEP=":"
case "$(uname -s)" in
  MINGW*|MSYS*|CYGWIN*) CP_SEP=";" ;;
esac

CLASSES=target/classes
OMIT=scripts-configs/randoop-omit-methods.txt

if [ "$1" = "sin-repok" ]; then
  WORK=target/randoop-sin-repok
  mkdir -p $WORK/classes
  cp -r src/main/java $WORK/src
  # 1) Quitar el contrato @CheckRep, solo en la copia
  sed -i '/^[[:space:]]*@CheckRep[[:space:]]*\r\?$/d' $WORK/src/ar/edu/unrc/game2048/{Board,Cell}.java
  javac -encoding UTF-8 --release 8 -cp lib/randoop-all-4.3.4.jar -d $WORK/classes $(find $WORK/src -name '*.java')
  # 2) Omitir el método, para que tampoco lo llame como un método común
  { cat $OMIT; echo; echo '.*repOK\(\)'; } > $WORK/omit.txt
  CLASSES=$WORK/classes
  OMIT=$WORK/omit.txt
fi

echo "Generando tests con Randoop"
java -cp "lib/randoop-all-4.3.4.jar${CP_SEP}$CLASSES" \
  randoop.main.Main gentests \
  --testclass=ar.edu.unrc.game2048.Board \
  --testclass=ar.edu.unrc.game2048.Cell \
  --testclass=ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom \
  --omit-classes-file=scripts-configs/randoop-omit-classes.txt \
  --omit-methods-file=$OMIT \
  --time-limit=10 \
  --junit-output-dir=src/test/java \
  --junit-package-name=randoopTests

echo "Ejecutando los tests con Maven"
mvn test
