# Entra a la copia del proyecto que tiene compilados los tests de Randoop
cd "$(dirname "$0")/../target/defensa/randoop"
# Carpeta donde quedan los resultados (trazas-nuevas)
O=../../../trazas-nuevas
# Dónde busca Java las clases: Daikon, el juego, los tests, RunTests y las librerías
export CLASSPATH="C:/Users/AGUSTIN/tools/daikon-5.9.0/daikon.jar;target/classes;target/test-classes;target/runner;$(cat target/cp.txt)"
# Comando de Chicory: registra solo Board y Cell (sin repOK), muestrea los métodos muy llamados y guarda en trazas/
C="java daikon.Chicory --ppt-select-pattern=game2048\.(Board|Cell)\b --ppt-omit-pattern=repOK --sample-start=2000 --output-dir=$O/trazas"
# Borra las trazas de la corrida anterior
rm -rf $O/trazas
# Traza los tests manuales y todos los de Randoop (el $(...) arma la lista de sus clases)
$C --dtrace-file=tests.dtrace.gz RunTests ar.edu.unrc.game2048.{BoardTest,CellTest} $(cd target/test-classes; ls randoopTests/*[0-9].class | sed 's/.class//;s|/|.|')
# Función que juega y traza una partida. $1: nombre de la traza, $2: True si usa un tablero construido
jugar() {
  # El fuzzer genera la partida, se la pasa al juego por la entrada y Chicory la traza (máximo 120 segundos)
  PYTHONPATH=../../../src/main/python python -c "from fuzzer import GameFuzzer;print(GameFuzzer($2).fuzz())" | timeout 120 $C --dtrace-file=$1.dtrace.gz ar.edu.unrc.game2048.MainCLI >/dev/null
  # 124 es el código con el que timeout avisa que tuvo que cortar
  if [ $? = 124 ]; then
    # Mata los procesos Java de esa partida que hayan quedado vivos
    powershell -c "gcim Win32_Process | ? CommandLine -like '*file=$1.dtrace*' | % { kill \$_.ProcessId -force }"
    # Espera a que suelten el archivo y borra la traza incompleta
    sleep 1; rm -f $O/trazas/$1.dtrace.gz
  # Fin del if
  fi
# Fin de la función
}
# Repite 100 veces
for i in {1..100}; do
  # Una partida normal, desde un tablero 4x4
  jugar fuzzer-$i False
  # Una partida desde un tablero construido por el fuzzer
  jugar tablero-$i True
# Fin del bucle
done
# Daikon lee todas las trazas (con hasta 8 GB de memoria) y escribe los invariantes
java -Xmx8g daikon.Daikon -o $O/output.inv.gz $O/trazas/*.gz > $O/invariantes.txt
