#!/usr/bin/env bash
set -eo pipefail
cd "$(dirname "$0")/.."

case "${1:-todas}" in
  todas)
    mvn clean test jacoco:report
    mvn pitest:mutationCoverage
    ;;
  evosuite)
    mvn -Palcance-comun clean test jacoco:report -Dtest=Board_ESTest,Cell_ESTest
    mvn -Palcance-comun pitest:mutationCoverage '-DtargetTests=ar.edu.unrc.game2048.*_ESTest'
    ;;
  *) echo "Uso: bash scripts-configs/medirSuite.sh todas|evosuite" >&2; exit 1 ;;
esac
