# 2048 · comandos para la defensa

Desde la raíz del repo

Maven usa Java 17 o superior. EvoSuite usa además un JDK 8 en `$HOME/.jdk/jdk8u504-b01` o en la ruta de `JAVA8_HOME`. Daikon requiere `lib/daikon.jar`. [Descarga de Daikon](https://plse.cs.washington.edu/daikon/download/)

## 1. Compilar

```bash
mvn test-compile
# Esperado: BUILD SUCCESS
# Clases: target/classes/ y target/test-classes/
```

## 2. Jugar

```bash
java -ea -cp target/classes ar.edu.unrc.game2048.MainCLI
# En la consola: N para empezar, W/A/S/D para mover y Q para salir.
```

## 3. Ejecutar los tests entregados

```bash
mvn test
# Esperado: cero fallos y errores. Reportes: target/surefire-reports/
```

Para repetir una sola suite, elegir una línea:

```bash
mvn -Dtest=BoardTest,CellTest,MainCLITest test
# Manuales: target/surefire-reports/
mvn -Dtest=Board_ESTest,Cell_ESTest test
# EvoSuite: target/surefire-reports/
mvn -Dtest=RegressionTest0 test
# Randoop: target/surefire-reports/
```

## 4. Medir EvoSuite en el alcance común

```bash
bash scripts-configs/medirSuite.sh evosuite
# Esperado: BUILD SUCCESS al terminar PITest
# JaCoCo: target/site/jacoco/index.html
# PITest: target/pit-reports/index.html
# Entrega: reportes/8_comparacion-final/4_evosuite-repok-det/alcance-comun/
```

## 5. Medir todas las suites

```bash
bash scripts-configs/medirSuite.sh todas
# Esperado: BUILD SUCCESS al terminar PITest
# JaCoCo: target/site/jacoco/index.html
# PITest: target/pit-reports/index.html
# Entrega: reportes/8_comparacion-final/7_suite-completa/
```

## 6. Generar tests con Randoop

```bash
bash scripts-configs/generarTests.sh randoop
# Esperado: BUILD SUCCESS después de ejecutar los tests nuevos
# Tests: target/defensa/randoop/src/test/java/randoopTests/
# Resultados: target/defensa/randoop/target/surefire-reports/
```

Variante: agregar `sin-repok` al comando. La corrida de defensa usa el constructor de tablero de tamaño fijo.

## 7. Generar tests con EvoSuite

```bash
bash scripts-configs/generarTests.sh evosuite
# Esperado: BUILD SUCCESS después de ejecutar los tests nuevos
# Tests: target/defensa/evosuite/src/test/java/ar/edu/unrc/game2048/
# Resultados: target/defensa/evosuite/target/surefire-reports/
# Logs de generación: target/defensa/evosuite/target/evosuite/
```

Variantes: agregar `sin-determinismo` o `sin-repok-sin-determinismo`.

## 8. Fuzzer de movimientos

```bash
python3 -m src.main.python.fuzzer moves | tee target/fuzzer-moves.txt
# Esperado: 20/20 PASS
# Resultado: target/fuzzer-moves.txt
```

## 9. Fuzzer de tableros

```bash
python3 -m src.main.python.fuzzer | tee target/fuzzer-tableros.txt
# Esperado: 20/20 PASS
# Resultado: target/fuzzer-tableros.txt
```

## 10. Fuzzer de mutaciones

```bash
python3 -m src.main.python.fuzzer mutate | tee target/fuzzer-mutate.txt
# Esperado: 0 problemas en 100 pruebas
# Resultado: target/fuzzer-mutate.txt
```

## 11. Daikon con tests manuales

```bash
bash scripts-configs/runDaikon.sh manual
# Traza nueva: target/daikon/manual/manual.dtrace.gz
# Invariantes: target/daikon/manual/invariantes.txt
# Última línea esperada del informe: Exiting Daikon.
```

## 12. Daikon con las cinco trazas de la entrega

```bash
bash scripts-configs/runDaikon.sh completo
# Trazas guardadas: daikon-traces/
# Invariantes: target/daikon/completo/invariantes.txt
# Última línea esperada del informe: Exiting Daikon.
```

## 13. Daikon con una partida del fuzzer

```bash
bash scripts-configs/runDaikon.sh partida
# Traza nueva: target/daikon/partida/partida.dtrace.gz
# Invariantes: target/daikon/partida/invariantes.txt
# Última línea esperada del informe: Exiting Daikon.
```

Informes de la entrega: `daikon-output.txt` y `daikon-output-completo.txt`.
