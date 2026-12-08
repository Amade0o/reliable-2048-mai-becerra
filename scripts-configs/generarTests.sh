#!/usr/bin/env bash
set -eo pipefail
cd "$(dirname "$0")/.."

case "${1:-}" in
  evosuite) script=runEvosuite.sh ;;
  randoop) script=runRandoop.sh ;;
  *) echo "Uso: bash scripts-configs/generarTests.sh evosuite|randoop [variante]" >&2; exit 1 ;;
esac

destino="target/defensa/$1"
mkdir -p "$destino"
cp -a src lib pom.xml scripts-configs "$destino/"
if [[ "$1" == evosuite ]]; then
  export JAVA8_HOME="${JAVA8_HOME:-$HOME/.jdk/jdk8u504-b01}"
  if [[ -f evosuite-1.0.6.jar ]]; then cp evosuite-1.0.6.jar "$destino/"; fi
else
  # Para la defensa, generar con el constructor de tamaño fijo.
  printf '\n%s\n' '.*Board\(int,\s*ar\.edu\.unrc\.game2048\.RandomNumGeneration\.IRandom\)' \
    >> "$destino/scripts-configs/randoop-omit-methods.txt"
fi
shift
cd "$destino"
bash "scripts-configs/$script" "$@"
