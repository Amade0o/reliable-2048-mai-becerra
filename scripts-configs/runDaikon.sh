#!/usr/bin/env bash
set -eo pipefail
cd "$(dirname "$0")/.."
modo=${1:-manual}
salida="target/daikon/$modo"
case "$modo" in
  manual|completo|partida) mkdir -p "$salida" ;;
  *) echo "Uso: bash scripts-configs/runDaikon.sh manual|completo|partida" >&2; exit 1 ;;
esac

if [[ "$modo" == completo ]]; then
  trazas=(daikon-traces/{Manual-BoardTest,Manual-CellTest,EvoSuite-Board,EvoSuite-Cell,Randoop}.dtrace.gz)
else
  mvn -q test-compile dependency:build-classpath -DincludeScope=test -Dmdep.outputFile=target/cp.txt
  cp_tests="lib/daikon.jar:target/classes:target/test-classes:target/runner:$(cat target/cp.txt)"
  trazas=("$salida/$modo.dtrace.gz")
  chicory=(java -cp "$cp_tests" daikon.Chicory '--ppt-select-pattern=ar\.edu\.unrc\.game2048\.(Board|Cell)([^A-Za-z0-9_]|$)' "--output-dir=$salida" "--dtrace-file=$modo.dtrace.gz")
  if [[ "$modo" == manual ]]; then
    mkdir -p target/runner
    javac -cp "$cp_tests" -d target/runner scripts-configs/RunTests.java
    "${chicory[@]}" RunTests ar.edu.unrc.game2048.BoardTest ar.edu.unrc.game2048.CellTest
  else
    python3 -c 'from src.main.python.fuzzer import MoveFuzzer; print("N"); print(MoveFuzzer().fuzz(), end="")' | "${chicory[@]}" ar.edu.unrc.game2048.MainCLI
  fi
fi
java -cp lib/daikon.jar daikon.Daikon -o "$salida/output.inv.gz" "${trazas[@]}" > "$salida/invariantes.txt"
