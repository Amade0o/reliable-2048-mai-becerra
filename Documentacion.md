# Bitácora del 2048

## Agosto · Assignment 1 · Probar y corregir el juego

La [consigna](docs/ASSIGNMENT-1.md) pedía probar el juego, documentar y corregir los errores, y refactorizar un problema de diseño en pasos chicos, manteniendo la suite en verde.

### JUnit y Maven · Pruebas de celdas y movimientos

- Probamos con JUnit los valores y fusiones de `Cell`, validamos que las fichas fueran potencias de dos y armamos tableros para probar las cuatro direcciones. Ejecutamos la suite con Maven.
- **Fin de partida (issue #4).** Si la única pareja disponible estaba en las últimas dos columnas, `isLosingBoard()` daba la partida por perdida. Incluimos la última columna en la comparación y agregamos pruebas en `BoardTest`.
- **Movimiento hacia abajo.** `moveDown()` se salteaba la fila 0. Extendimos el recorrido y probamos fichas en esa fila con y sin fusión. También cerramos los issues #1 y #2, cuyo detalle queda pendiente de recuperar.

### Strategy · Una sola regla de fusión

- Elegimos la duplicación entre los cuatro movimientos como problema de diseño. En `strategy-pattern` concentramos la fusión en `Board.move` y delegamos en cada estrategia la lectura y escritura según la dirección. La consola siguió usando los mismos métodos.

## Septiembre · Assignment 2 · Averiguar qué detectaban nuestros tests

La [segunda consigna](docs/ASSIGNMENT-2.md) pedía medir la suite inicial, mejorarla, generar pruebas con Randoop y repetir el análisis después de agregar invariantes de representación (`repOK()`).

### JaCoCo · Medir la cobertura de las pruebas manuales

- **Tomamos una medición de partida.** Cuando cerró Classroom, llevamos el trabajo anterior al repositorio nuevo. Usamos JaCoCo para medir qué instrucciones y ramas de `Cell` y `Board` recorrían nuestros tests. Esa medición inicial nos sirvió para decidir qué caminos probar después.

### PITest · Evaluar los tests con pruebas de mutación

- Con PITest introdujimos cambios pequeños en el código y volvimos a ejecutar los tests para ver cuáles detectaban esos cambios.
- **PITest mostró un test que podía pasar por el motivo equivocado.** En un tablero de tamaño 5, pedir la columna 5 debe fallar. Aun si se rompía `validatePosition`, el acceso al arreglo lanzaba una excepción compatible y el test seguía pasando. Probamos índices inválidos tanto en filas como en columnas y comprobamos el mensaje para distinguir la excepción de nuestra validación. También verificamos que los extremos válidos, 0 y 4, siguieran funcionando.
- **Revisamos qué pruebas se estaban ejecutando.** En `CellTest` encontramos un método sin `@Test` y recuperamos esa prueba. Agregamos los dos órdenes de una fusión con una celda vacía y, en paralelo, cubrimos la condición de tablero ganador.

### System Stubs · Simular la entrada y salida de la consola

- **Probamos el juego desde la consola.** En `test-MainCLI` usamos System Stubs para simular la entrada y leer la salida. Al integrar las pruebas de consola y las de tablero, resolvimos un conflicto en `BoardTest` y ajustamos la lectura de la salida. Después de incorporar el soporte de EvoSuite de la plantilla, reparamos el `pom.xml` para usar EvoSuite, JaCoCo y PITest en el mismo proyecto.
- **Volvimos a medir y guardamos el punto de comparación.** La rama `mutation-coverage` y la etiqueta `mejora-manual-fase-2` identifican la medición de los tests manuales mejorados.

### EvoSuite · Primera generación automática de tests

- **Por qué empezamos con EvoSuite.** Aunque la consigna escrita indicaba Randoop, el profesor nos dio la opción de usar cualquiera de las dos herramientas. Para esta práctica nos pareció mejor opción EvoSuite.
- **Qué hicimos.** El 11 de septiembre incorporamos primero los tests de `Cell` y después los de `Board`. EvoSuite usa búsqueda evolutiva para generar secuencias de llamadas guiadas por cobertura. En la rama `evosuite` marcamos con `@Ignore` algunos tests inestables que dependían de dónde aparecía la ficha siguiente y guardamos la medición en `evosuite-record`.

### repOK() · Comprobar los invariantes de representación

- Agregamos `repOK()` para comprobar que cada objeto conservara un estado válido. Ese mismo día volvimos a generar pruebas de `Cell` y `Board` con EvoSuite y guardamos la medición en `evosuite-repok`. Ambas corridas quedaron en el historial de `main` al integrar la siguiente consigna (`entrega-assigment-2`).

## Septiembre · Assignment 3 · Generar pruebas y repetir las partidas

La [tercera consigna](docs/ASSIGNMENT-3.md), incorporada el 17 de septiembre, pedía usar EvoSuite, comparar sus tests con las suites anteriores e implementar un fuzzer para la consola. Como ya habíamos trabajado con EvoSuite en el Assignment 2, el profesor nos indicó que esta vez hiciéramos la generación con Randoop. Ese mismo día incorporamos sus tests al repositorio.

### Randoop · Generar secuencias de llamadas reproducibles

- Randoop combina llamadas a constructores y métodos y usa el resultado de cada ejecución para elegir qué secuencias seguir extendiendo. En nuestro caso importaba poder repetirlas con las mismas fichas.
- En `flakey-fix` agregamos un constructor de `Board` que recibe el generador de números y configuramos Randoop para usar uno determinista. Así las pruebas podían repetir la misma secuencia y el juego seguía usando azar. Integramos esa rama en `main`.

### Fuzzing aleatorio · Enviar movimientos a la consola

- **En paralelo armamos el primer fuzzer.** Python generaba movimientos y los enviaba por la entrada estándar a `MainCLI`. Para detectar si un movimiento dejaba inválido el tablero, arrancamos Java con `-ea`. Eso activaba los `assert` que comprueban `repOK()` durante la partida.

### Comparación de suites · Medir las pruebas manuales y generadas

- **Nos quedaban dos pendientes al cerrar la semana.** Faltaba medir Randoop con JaCoCo y PITest y escribir el informe, que valía el 25 % de la entrega. Corrimos las suites por separado, guardamos también una medición de EvoSuite con pruebas reproducibles y ordenamos los resultados para poder compararlos. La etiqueta `assigment3` y la rama `Seminario-en-Ciencias-de-la-Computacion-main` quedaron en esa versión. [Mediciones por suite](reportes/) · [Informe](docs/report.md)

## Octubre · Assignment 4 · Evaluar lo que Daikon infería

La [cuarta consigna](docs/ASSIGNMENT-4.md) pedía registrar ejecuciones de `Cell` y `Board`, evaluar las propiedades que infiriera Daikon y compararlas con los `repOK()` que habíamos escrito.

### Chicory · Registrar lo que ocurre durante los tests

- **Observamos una primera muestra.** Sincronizamos la plantilla, ajustamos el POM y `CellTest`, y guardamos una corrida de Chicory centrada en esa clase de test. Chicory registraba valores durante las ejecuciones y Daikon buscaba propiedades que se cumplieran en esas trazas.

### Daikon · Inferir y evaluar invariantes

- **Encontramos una propiedad demasiado fuerte.** En la salida inicial figuraba «el puntaje vale 0 o 4». Con dos fusiones de 2 ya se puede llegar a 8. Para evaluar cuánto dependían las conclusiones de los tests elegidos, ampliamos la muestra. [Salida inicial de Daikon](daikon-output.txt)
- **Para el punto 3.3 sumamos las suites generadas.** A `BoardTest` y `CellTest` agregamos `Board_ESTest`, `Cell_ESTest` y `RegressionTest0`. Dejamos afuera `MainCLITest` porque queríamos observar las operaciones del tablero y de sus celdas.

#### Qué pasó al ampliar las corridas

| Problema | Causa | Qué hicimos |
|---|---|---|
| **Randoop · Trazas de cientos de MB** | Chicory registraba toda la grilla. `test54` creaba 2048 × 2048 celdas (unos 4 millones). `test45` y `test49` creaban tableros de 97 × 97 por la conversión `(int) 'a'`. | Agregamos `-x` a `RunTests.java` y excluimos solo esos tres tests de la medición. |
| **EvoSuite · Traza corrupta** | Con un tablero de 633 × 633, `test25` superaba los 4 segundos bajo instrumentación. Su hilo seguía escribiendo durante el test siguiente y Daikon devolvía `Bad modbit`. | Excluimos `Board_ESTest#test25` y guardamos una traza por clase para repetir cada corrida por separado. |
| **Windows · Archivo ocupado** | Al interrumpir Chicory, una JVM hija podía seguir escribiendo. | Cerrábamos ese proceso antes de reintentar. |
| **Windows · Datos viejos en la traza** | Si la nueva traza era más corta, quedaba parte de la anterior al final. | Borrábamos el archivo anterior antes de regenerarlo. |

Instrumentamos `Board` y `Cell` y omitimos las llamadas internas a `repOK()`.

**Comando de Randoop en PowerShell** (classpath en `$cp`)

```powershell
# Ejemplo: Randoop sin los tests con tableros enormes
java -cp $cp daikon.Chicory '--ppt-select-pattern=ar\.edu\.unrc\.game2048\.(Board|Cell)([^A-Za-z0-9_]|$)' `
     --ppt-omit-pattern=repOK --output-dir=daikon-traces --dtrace-file=Randoop.dtrace.gz `
     RunTests -x:randoopTests.RegressionTest0#test45 `
              -x:randoopTests.RegressionTest0#test49 `
              -x:randoopTests.RegressionTest0#test54 `
              randoopTests.RegressionTest0
```

**Registro técnico de las cinco trazas**

| Traza | Tests | Tamaño |
|---|---|---|
| `Manual-CellTest` | 22 de 22 | ~7 KB |
| `Manual-BoardTest` | 47 de 47 | ~223 KB |
| `EvoSuite-Cell` | 25 de 25 | ~3 KB |
| `EvoSuite-Board` | 39 de 39 (sin `test25`) | ~329 KB |
| `Randoop` | 51 de 51 (sin `test45`, `test49`, `test54`) | ~122 KB |

### Qué aprendimos al comparar las trazas

Con Chicory registramos el estado de `Board` y `Cell` durante los tests. Con Daikon buscamos propiedades que se cumplieran en esas ejecuciones. Al comparar la muestra manual con las cinco trazas juntas, pudimos decidir qué propiedades servían como chequeos del juego.

| Qué observamos | Qué concluimos |
|---|---|
| **Puntaje y tamaño.** Con los tests manuales, Daikon propuso que el puntaje solo valía 0 o 4 y que el tamaño solo podía ser 2, 4 o 5. Al sumar EvoSuite y Randoop, aparecieron `score >= 0` y `size >= 1` en su lugar. | Las listas describían los valores que habíamos probado. Las condiciones más generales coincidían con reglas que ya verificábamos en `Board.repOK()`. |
| **Generador de fichas.** En ambas muestras, `randomGeneration` siempre tenía un valor distinto de `null`. Revisamos el constructor y vimos que ya exigía esa condición, pero faltaba comprobarla en `Board.repOK()`. | Agregamos el chequeo a `repOK()` para detectar un tablero con generador nulo también después de construirlo. |
| **Un límite de puntaje engañoso.** Incluso con las cinco trazas, Daikon seguía proponiendo que el puntaje era menor que 2048. | Descartamos esa propiedad. El puntaje acumula el valor de cada fusión y puede superar 2048. Que todas las partidas observadas la cumplieran era insuficiente para convertirla en una regla. |

Reunimos las corridas ampliadas y la comparación con nuestros invariantes en el informe. [Salida inicial](daikon-output.txt) · [Salida completa](daikon-output-completo.txt) · [Invariantes](daikon-traces/output-completo.inv.gz) · [Informe](docs/report.md)

## Noviembre · Ampliación del fuzzer para probar la carga de tableros

- **Quisimos elegir con qué tablero empezaba cada partida.** Agregamos un constructor que recibe el tablero como texto y lo conectamos con la opción `Y` de la consola. Al terminar la carga, el programa volvía a preguntar cómo iniciar la partida. Agregamos el `break` que faltaba para salir de ese bucle.
- **Revisamos qué datos aceptaba el constructor.** Validamos la cantidad de filas y columnas. También corregimos el mensaje para una celda de valor 3. El valor es positivo, pero incumple la regla de potencia de dos.

### Fuzzing con gramática y mutación · Generar y alterar tableros

- **Pasamos de generar movimientos a modificar la entrada.** Partíamos de tableros generados según la gramática de filas y celdas. El mutador cambiaba caracteres del tablero antes de enviarlo. Comparamos lo que debía pasar según el formato con la respuesta real del juego. Eso nos permitió distinguir tres problemas en la carga manual.

En los tres ejemplos elegimos `Y` e ingresamos el tamaño y el tablero en líneas separadas.

| Tamaño y tablero | Qué pasó | Qué cambiamos |
|---|---|---|
| `x` y `2,0;0,2` | La conversión del tamaño lanzaba una excepción sin capturar. | `MainCLI` captura la excepción, explica el motivo y termina la carga. |
| `2` y `+32,0;0,2` | El juego aceptaba la celda porque Java puede convertir `+32` a entero. | En `Board` exigimos que la celda contenga solo dígitos antes de convertirla. |
| `2` y `2,0;0,2;` | El juego aceptaba el separador sobrante porque Java descartaba la fila vacía del final. | Usamos `split(..., -1)` para conservarla y detectar la fila de más. Aplicamos el mismo criterio a una coma al final de una fila. |

Primero corregimos la excepción sin capturar. Una vez que la consola pudo informar los rechazos de forma controlada, distinguimos los dos casos en que aceptaba entradas mal formadas. Estos hallazgos corresponden a la ampliación de noviembre. En el informe de septiembre, el fuzzer todavía enviaba movimientos. [Registro de errores del fuzzer](docs/errores-fuzzer.md)
