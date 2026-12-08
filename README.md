# 2048 · comandos para la defensa

Bash, desde la raíz de este repo (la carpeta con `pom.xml`).
Java 17 o superior para Maven. Para generar con EvoSuite, JDK 8 en `$HOME/.jdk/jdk8u504-b01` o indicado con `JAVA8_HOME`.
Para Daikon, guardar `daikon.jar` en `lib/`. [Descarga](https://plse.cs.washington.edu/daikon/download/)

## Compilar y jugar

```bash
mvn clean test-compile
java -ea -cp target/classes ar.edu.unrc.game2048.MainCLI
```

## Tests entregados

```bash
mvn test                                           # todos
# Resultados: target/surefire-reports/
mvn -Dtest=BoardTest,CellTest,MainCLITest test     # manuales
# Corrida guardada: reportes/8_comparacion-final/1_manuales/
mvn -Dtest=Board_ESTest,Cell_ESTest test           # EvoSuite
# Corrida guardada: reportes/8_comparacion-final/4_evosuite-repok-det/
mvn -Dtest=RegressionTest0 test                    # Randoop
# Corrida guardada: reportes/8_comparacion-final/6_randoop-repok/
```

## JaCoCo y PITest

```bash
bash scripts-configs/medirSuite.sh todas
# Cobertura: target/site/jacoco/index.html
# Mutaciones: target/pit-reports/index.html
# Comparación guardada: reportes/8_comparacion-final/

bash scripts-configs/medirSuite.sh evosuite
# Solo EvoSuite, alcance común: target/site/jacoco/index.html y target/pit-reports/index.html
# Corrida guardada: reportes/8_comparacion-final/4_evosuite-repok-det/alcance-comun/
```

## Generar tests nuevos

Cada generador trabaja en una copia dentro de `target/defensa/`.

```bash
bash scripts-configs/generarTests.sh evosuite
# Tests: target/defensa/evosuite/src/test/java/ar/edu/unrc/game2048/
# Logs: target/defensa/evosuite/target/evosuite/

bash scripts-configs/generarTests.sh randoop
# Para esta corrida, Randoop usa el constructor de tablero de tamaño fijo.
# Tests: target/defensa/randoop/src/test/java/randoopTests/
```

Variantes de EvoSuite: agregar `sin-determinismo` o `sin-repok-sin-determinismo`. Para Randoop: `sin-repok`.

## Fuzzer

```bash
mvn compile
python3 -m src.main.python.fuzzer moves | tee target/fuzzer-moves.txt   # 20 partidas con movimientos aleatorios
# Resultado: target/fuzzer-moves.txt
python3 -m src.main.python.fuzzer | tee target/fuzzer-tableros.txt   # 20 tableros y sus movimientos
# Resultado: target/fuzzer-tableros.txt
python3 -m src.main.python.fuzzer mutate | tee target/fuzzer-mutate.txt   # 100 pruebas de aceptación y rechazo
# Resultado: target/fuzzer-mutate.txt
```

## Daikon

```bash
bash scripts-configs/runDaikon.sh manual
# Traza nueva de BoardTest y CellTest: target/daikon/manual/manual.dtrace.gz
# Invariantes: target/daikon/manual/invariantes.txt

bash scripts-configs/runDaikon.sh completo
# Trazas guardadas de manuales, EvoSuite y Randoop: daikon-traces/
# Nueva inferencia: target/daikon/completo/invariantes.txt

bash scripts-configs/runDaikon.sh partida
# Traza nueva del fuzzer: target/daikon/partida/partida.dtrace.gz
# Invariantes: target/daikon/partida/invariantes.txt
# Informes de la entrega: daikon-output.txt y daikon-output-completo.txt
```
