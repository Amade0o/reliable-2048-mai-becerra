# REPORT.MD

En el Assignment 1 escribimos pruebas unitarias con JUnit para `Cell` y `Board`. Con esas pruebas corregimos errores en los movimientos y en la detección de fin de partida, y refactorizamos los cuatro movimientos con el patrón Strategy. Esa suite manual fue el punto de partida para las mediciones del Assignment 2.

## REPORT PARA EL ASSIGNMENT 2.

La consigna escrita pedía generar tests con Randoop, pero el profesor nos permitió elegir entre Randoop y EvoSuite. Elegimos EvoSuite y registramos las métricas de los tests generados.

## REPORT PARA EL ASSIGNMENT 3.

La consigna de esta entrega pedía usar EvoSuite. Como ya lo habíamos usado en el Assignment 2, el profesor nos indicó que hiciéramos la fase 1 con Randoop. Las dos herramientas se ejecutan con los scripts `scripts-configs/runEvosuite.sh` y `scripts-configs/runRandoop.sh`.

### Fase 1 · Generación de tests con Randoop

#### 1.1

Se ejecutó Randoop sobre `Board`, `Cell` y `DeterministicRandom`. Los inputs generados se describen en 1.2.

#### 1.2

##### What kinds of inputs did RANDOOP (not evosuite) generate?

- **Referencias nulas** son enviadas a constructores y metodos para verificar manejo de excepciones
- **Conversiones de caracteres a enteros** (Casteos de primitivos): Se emplean literales de tipo char casteados implícita o explícitamente a enteros para definir coordenadas o dimensiones
- **Valores Límite e Inválidos:** Dimensiones de tablero no válidas como 0, o tamaños inusuales como 1 y 97. También posiciones como Position(2048, 0) o Position(32, 100) y accesos fuera de rango como getCell(0, 10)
- **Secuencias de números pseudoaleatorios fijas:** Arreglos de enteros repetitivos como new Integer[] { 100, 1, 1, 10, 1 } utilizados para instanciar la clase DeterministicRandom y controlar las posiciones de aparición de fichas
- **Enumeraciones y tipos incompatibles:** Direcciones del tablero (Direction.UP, RIGHT, LEFT, DOWN), e instancias de objetos no relacionados (String, Board, short) pasados como parámetro a métodos .equals()

##### Are the test oracles (assertions) meaningful, or are they mostly regression assertions?

Son mayormente aserciones de regresión debido a la naturaleza de randoop

##### Are there any tests that seem fragile or hard to understand?

Si, los tests no son para nada faciles de leer, son en muchos casos muy largos, con llamadas complejas y muchas instrucciones. Ademas son fragiles debido a muchas dependencias de toString() para verificar el buen funcionamiento

### Assignment 3 — Comparación EvoSuite vs. Randoop, Fuzzer y Reflexiones

#### Cronología

| Fecha | Qué cambió | Registro |
|---|---|---|
| 13/08 – 09/09 | Tests manuales de `Cell`, `Board` y la consola | `reportes/1_baseline/`, `reportes/2_test-manuales-record/` |
| 11/09 | Primeros tests de EvoSuite | `reportes/3_evosuite-record/` |
| 11/09 | Se agrega `repOK()` y se vuelve a correr EvoSuite | `reportes/4_evosuite-repok-record/` |
| 17/09 | Se completa el fuzzer. Se agregan `IRandom`, `DeterministicRandom` y Randoop | |
| 22/09 | Registros de Randoop y de EvoSuite con `DeterministicRandom` | `reportes/5_randoop-record/`, `reportes/6_randoop-sin-repok-record/`, `reportes/evosuite-noflaky-record/` |
| 15/10 | Assignment 4: Daikon | |
| 05/11 | Constructor `Board(int, String)` y fuzzer con gramática y mutación | |
| 02/12 | Corrección de `Cell(1)`, nuevo script de EvoSuite y tests regenerados | `reportes/7_cell1-fix-record/` |
| 04/12 | Variantes en los scripts y comparación de todas las técnicas sobre el mismo código | `reportes/8_comparacion-final/` |

#### Medidas históricas (código anterior a los cambios)

Valores tal como se midieron en su momento.

| Técnica | Instruction Cov. (JaCoCo) | Line Cov. (JaCoCo) | Branch Cov. (JaCoCo) | Mutation Cov. (PIT) | Test Strength (PIT) |
|---|---|---|---|---|---|
| Tests manuales (Assignment 1) | 93% (misses 81/1280) | 97% (misses 8/236) | 96% (misses 6/159) | 91% (187/206) | 94% (187/200) |
| EvoSuite (sin repOK(), sin DeterministicRandom) | 61% (misses 618/1603) | 61% (misses 117/297) | 59% (misses 91/225) | 46% (109/239) | 75% (109/145) |
| EvoSuite + repOK() como oráculo (sin DeterministicRandom) | 78% (misses 346/1603) | 76% (misses 72/297) | 72% (misses 63/225) | 56% (134/239) | 68% (134/197) |
| EvoSuite + repOK() + DeterministicRandom | 80% (misses 316/1603) | 77% (misses 68/297) | 73% (misses 59/225) | 76% (182/239) | 91% (182/201) |
| Randoop (sin repOK(), con DeterministicRandom) | 67% (misses 532/1603) | 66% (misses 102/297) | 59% (misses 93/225) | 60% (143/239) | 88% (143/163) |
| Randoop + repOK() como contrato (con DeterministicRandom) | 72% (misses 443/1603) | 72% (misses 84/297) | 61% (misses 87/225) | 56% (135/239) | 86% (135/157) |

Estas filas no miden el mismo código: los tests manuales se midieron sobre 236 líneas y el resto sobre 297. Además, en la corrida de Randoop "sin `repOK()`" solo se había quitado el contrato, y los tests seguían llamando a `repOK()` como un método más.

Después de corregir `Cell(1)` (02/12, 345 líneas) se midió:

| Técnica | Instruction Cov. (JaCoCo) | Line Cov. (JaCoCo) | Branch Cov. (JaCoCo) | Mutation Cov. (PIT) | Test Strength (PIT) |
|---|---|---|---|---|---|
| EvoSuite + repOK() + DeterministicRandom | 75% (misses 459/1862) | 71% (misses 100/345) | 70% (misses 78/257) | 66% (179/270) | 86% (179/207) |
| Randoop + repOK() como contrato (con DeterministicRandom) | 70% (misses 557/1862) | 68% (misses 109/345) | 62% (misses 97/257) | 51% (137/270) | 79% (137/173) |

#### Comparación final (todas las técnicas sobre el mismo código)

**Todo el programa**

| Técnica | Instruction Cov. (JaCoCo) | Line Cov. (JaCoCo) | Branch Cov. (JaCoCo) | Mutation Cov. (PIT) | Test Strength (PIT) |
|---|---|---|---|---|---|
| Tests manuales | 76% (misses 429/1862) | 81% (misses 63/345) | 75% (misses 64/257) | 79% (213/270) | 92% (213/231) |
| EvoSuite (sin repOK(), sin DeterministicRandom) | 76% (misses 440/1862) | 72% (misses 96/345) | 72% (misses 70/257) | 57% (154/270) | 79% (154/194) |
| EvoSuite + repOK() (sin DeterministicRandom) | 75% (misses 449/1862) | 71% (misses 98/345) | 71% (misses 74/257) | 50% (134/270) | 63% (134/214) |
| EvoSuite + repOK() + DeterministicRandom | 67% (misses 605/1862) | 64% (misses 122/345) | 63% (misses 94/257) | 65% (175/270) | 91% (175/192) |
| Randoop (sin repOK(), con DeterministicRandom) | 62% (misses 705/1862) | 61% (misses 132/345) | 54% (misses 116/257) | 48% (129/270) | 81% (129/159) |
| Randoop + repOK() como contrato (con DeterministicRandom) | 62% (misses 705/1862) | 61% (misses 132/345) | 54% (misses 116/257) | 47% (128/270) | 81% (128/159) |
| Suite completa actual (manuales + EvoSuite y Randoop con repOK() y DeterministicRandom) | 83% (misses 303/1862) | 86% (misses 46/345) | 78% (misses 54/257) | 86% (232/270) | 96% (232/241) |

**Lógica del juego (alcance común)**

Sin `MainCLI`, `MathRandom` ni `DeterministicRandom`, que no todas las técnicas pueden usar. Se excluyen solo clases: los constructores de `Board` y `repOK()` siguen contando, aunque no todas las variantes puedan llamarlos directamente.

| Técnica | Instruction Cov. (JaCoCo) | Line Cov. (JaCoCo) | Branch Cov. (JaCoCo) | Mutation Cov. (PIT) | Test Strength (PIT) |
|---|---|---|---|---|---|
| Tests manuales | 79% (misses 314/1536) | 85% (misses 37/258) | 76% (misses 53/226) | 83% (188/227) | 93% (188/202) |
| EvoSuite (sin repOK(), sin DeterministicRandom) | 91% (misses 124/1536) | 94% (misses 13/258) | 82% (misses 39/226) | 55% (125/227) | 65% (125/192) |
| EvoSuite + repOK() (sin DeterministicRandom) | 91% (misses 131/1536) | 94% (misses 15/258) | 81% (misses 42/226) | 59% (134/227) | 63% (134/212) |
| EvoSuite + repOK() + DeterministicRandom | 79% (misses 321/1536) | 82% (misses 44/258) | 70% (misses 66/226) | 75% (170/227) | 91% (170/187) |
| Randoop (sin repOK(), con DeterministicRandom) | 72% (misses 416/1536) | 79% (misses 53/258) | 61% (misses 87/226) | 54% (123/227) | 80% (123/154) |
| Randoop + repOK() como contrato (con DeterministicRandom) | 72% (misses 416/1536) | 79% (misses 53/258) | 61% (misses 87/226) | 55% (124/227) | 81% (124/154) |
| Suite completa actual | 85% (misses 230/1536) | 88% (misses 29/258) | 79% (misses 46/226) | 89% (202/227) | 98% (202/207) |

**Cómo se obtuvo**

- Cada carpeta de `reportes/8_comparacion-final/` guarda los tests, JaCoCo y PITest; la subcarpeta `alcance-comun/` tiene la segunda medición, hecha con `mvn clean test jacoco:report org.pitest:pitest-maven:mutationCoverage -Palcance-comun`.
- EvoSuite: `scripts-configs/runEvosuite.sh` (con `repOK()` y `DeterministicRandom`), `... sin-determinismo` y `... sin-repok-sin-determinismo`.
- Randoop: `scripts-configs/runRandoop.sh` y `... sin-repok`. En ambas se omiten los constructores de `Board` que usan azar, incluido `Board(int, String)`.
- En las variantes sin determinismo se marcaron con `@Ignore` los tests inestables (8 de 73 sin `repOK()` y 9 de 84 con `repOK()`) y se quitaron las referencias a la librería de EvoSuite. Los archivos originales de `Board` están como `Board_ESTest.java.original`.

## Comparación EvoSuite vs. Randoop

*Similitudes*

- Las dos herramientas crean pruebas de forma automática. Para ello, combinan diferentes constructores y métodos públicos de las clases, sin necesidad de escribir las pruebas una por una.
- Ninguna de las dos entiende la intención del programa: ambas producen mayormente *aserciones de regresión* (assertEquals contra el valor que efectivamente devolvió el método en el momento de la generación), no aserciones basadas en la especificación. Esto se nota fuerte en los tests generados para Board y Cell, donde las aserciones dependen de toString() en vez de expresar la propiedad que debería cumplirse.
- Ambas generan tests frágiles y poco legibles para un humano: nombres autogenerados (test01, test02...), secuencias de llamadas largas y poco relacionadas con un escenario de uso real del juego.

*Diferencias*

- *Estrategia de búsqueda*: EvoSuite usa un algoritmo evolutivo que intenta
  aumentar la cobertura de ramas, instrucciones y excepciones. Randoop genera
  secuencias aleatorias de llamadas, elimina las que fallan o no aportan
  información y conserva las que descubren estados nuevos.
- *Entradas generadas*: Randoop produjo más casos límite, como referencias
  nulas, dimensiones inválidas, posiciones fuera de rango, valores fijos para
  `DeterministicRandom` y objetos incompatibles usados con `equals()`. EvoSuite
  generó secuencias más dirigidas a cubrir condiciones específicas de `Board`
  y `Cell`, aunque también usó datos artificiales.
- *Cobertura*: sobre el mismo código, con `repOK()` y `DeterministicRandom` en
  las dos herramientas, EvoSuite quedó arriba de Randoop en líneas (64% frente a
  61%), ramas (63% frente a 54%), mutation score (65% frente a 47%) y test
  strength (91% frente a 81%). En la lógica del juego la diferencia es de 82%
  frente a 79% en líneas y de 75% frente a 55% en mutation score.
- *Uso de `repOK()`*: en EvoSuite sin `DeterministicRandom`, en estas corridas
  agregar `repOK()` no mejoró los resultados (líneas de 72% a 71%, mutation
  score de 57% a 50%). En Randoop las dos variantes generaron 56 tests con la
  misma cobertura, y los mutantes detectados difieren en uno. El contrato sirve
  para detectar violaciones del invariante durante la generación y no se
  encontró ninguna.
- *Uso de `DeterministicRandom` en EvoSuite*: con `repOK()` en ambas corridas,
  el mutation score subió de 50% a 65% y el test strength de 63% a 91%, y no
  hizo falta desactivar tests. La cobertura de líneas bajó de 71% a 64% porque
  con determinismo EvoSuite no puede usar `Board()`, `Board(int)` ni
  `Board(int, String)`.
- *Test strength*: entre los generadores, el mejor valor fue el de EvoSuite con
  `repOK()` y `DeterministicRandom` (91%), seguido por Randoop (81%), EvoSuite
  sin `repOK()` (79%) y EvoSuite con `repOK()` sin determinismo (63%).

*Fortalezas y debilidades*

| | Fortalezas | Debilidades |
|---|---|---|
| EvoSuite | Búsqueda dirigida por cobertura; bueno para forzar ramas puntuales; con DeterministicRandom logra aserciones precisas | Sin DeterministicRandom, los tests generados son inestables/flaky en los métodos que usan Math.random() |
| Randoop | Exploración feedback-directed encuentra bugs con entradas inválidas/límite, buen test strength | Cobertura más pareja pero no maximizada específicamente, tests aún más largos/difíciles de leer, dependencia fuerte de toString() en las aserciones generadas |

#### Cómo funciona el fuzzer y qué se implementó en fuzz()

##### Primera etapa: movimientos aleatorios

El fuzzer (`src/main/python/fuzzer/`) sigue la estructura propuesta por The Fuzzing Book: separa la generación de entradas (Fuzzer) de la ejecución del programa bajo prueba (Runner).

- *CLIRunner* lanza el juego como subproceso (java -ea -cp ./target/classes ar.edu.unrc.game2048.MainCLI), le manda la entrada fuzzeada por stdin, y clasifica el resultado:
  - PASS si el proceso termina con código 0 y sin salida en stderr.
  - FAIL si el proceso termina con código distinto de 0 o escribe algo en stderr (por ejemplo, una excepción no capturada o un AssertionError de un assert repOK() fallido).
  - UNRESOLVED si el proceso no termina dentro del timeout (10s), lo que se interpreta como colgado.
- *MoveFuzzer.fuzz()* genera un input válido: elige una longitud aleatoria entre min_length y max_length (por defecto 10 a 50), y por cada posición elige una tecla al azar de manera uniforme entre a, s, w, d (izquierda, abajo, arriba, derecha). Al final agrega q para salir prolijamente. Cada tecla queda en su propia línea, terminando en \n, tal como requiere el CLI:

  ```python
  def fuzz(self) -> str:
      length = random.randint(self.min_length, self.max_length)
      moves = [random.choice(KEYS) for _ in range(length)]
      moves.append('q')
      return '\n'.join(moves) + '\n'
  ```

  Es un fuzzer puramente aleatorio, sin mutación de casos previos ni gramática más elaborada: cada movimiento es independiente y equiprobable, lo que es suficiente para este programa porque el alfabeto de entradas válidas es muy chico (4 movimientos + salir) y el estado del juego (Board) es lo que realmente varía en cada corrida según el azar interno del juego.
- main() corre 20 trials, imprime el resultado de cada uno y un resumen final con la cantidad de PASS/FAIL/UNRESOLVED.

##### Segunda etapa: tableros generados por gramática y mutación

Después se agregó un constructor `Board(int, String)`, que permite cargar un tablero desde el CLI, y se extendió el fuzzer para atacar esa entrada:

- *BoardFuzzer* genera tableros válidos según la gramática `board ::= row (";" row){n-1}`, `row ::= cell ("," cell){n-1}`, donde cada celda es 0 o una potencia de 2 (de 2 a 1024).
- *ManualBoardRunner* elige tablero manual (`Y`) y envía por stdin el tamaño, el tablero y una secuencia de movimientos de MoveFuzzer. Es lo que hoy usa main() (`python3 -m src.main.python.fuzzer`).
- *BoardMutator* aplica, con 20% de probabilidad, una mutación de un carácter (insertar, borrar o reemplazar) para obtener tableros probablemente inválidos.
- *fuzz_board_mutations* (`python3 -m src.main.python.fuzzer mutate`) corre 100 pruebas y usa `is_valid_board` como oráculo: reporta crashes, timeouts, tableros válidos rechazados y tableros inválidos aceptados.

#### Bugs encontrados

##### Primera etapa: sin fallas

Se corrió el fuzzer con -ea habilitado (assertions activas) y con assert repOK() integrado en Board, Cell y MainCLI (ver src/main/java/ar/edu/unrc/game2048/MainCLI.java:37-80, que llama a repOK() después de cada movimiento).

En 20 corridas de secuencias aleatorias de 10 a 50 movimientos no se encontró ningún crash ni ninguna violación de repOK():

```
Summary:
  PASS        : 20/20
  FAIL        : 0/20
  UNRESOLVED  : 0/20
```

No se identificaron bugs reproducibles con el fuzzer en esa configuración. Esto es consistente con que repOK() ya estaba bien integrado desde el Assignment 2 y con que el espacio de movimientos válidos es reducido: el fuzzer nunca envía teclas inválidas (solo a/s/w/d/q), así que no ejercita las rutas de manejo de entrada inválida del CLI. Una extensión natural sería agregar ocasionalmente teclas fuera del alfabeto válido o inputs mal formados (líneas vacías, mayúsculas, EOF anticipado) para estresar también el parsing de comandos del MainCLI, no solo la lógica del tablero.

##### Segunda etapa: 3 bugs en la carga de tableros

Al atacar la entrada del tablero con GrammarFuzzer y Mutator aparecieron tres bugs, ya corregidos (ver `docs/errores-fuzzer.md`):

| Bug | Entrada de ejemplo (una línea por `/`) | Arreglo |
|---|---|---|
| `MainCLI` crasheaba con cualquier tablero inválido (excepción sin capturar) | `Y / 1 / abc / q` | `MainCLI` captura `IllegalArgumentException`, imprime `Invalid board: <mensaje>` y termina |
| `Board` aceptaba celdas con signo `+`, porque `Integer.parseInt` lo admite | `Y / 1 / +32 / q` | Cada celda debe cumplir `[0-9]+` |
| `Board` aceptaba `,` o `;` de más al final, porque `split` descarta los vacíos finales | `Y / 1 / 2, / q` | Se usa `split(..., -1)` |

Los bugs 2 y 3 aparecieron recién después de arreglar el 1, porque el crash los tapaba.

#### Reflexiones: ¿qué técnica fue más efectiva para este programa?

##### Para cobertura de código

Sobre el código final, los tests manuales son la técnica individual más
  efectiva en todo el programa (81% líneas / 75% ramas / 79% mutation score),
  porque fueron escritos entendiendo la especificación del juego y apuntando a
  los casos límite del dominio. En la lógica del juego, EvoSuite sin
  `DeterministicRandom` cubre más líneas (94% frente a 85%), pero detecta muchos
  menos mutantes (55% y 59% frente a 83%). Sumar las suites generadas a los
  tests manuales da el mejor resultado (86% líneas / 86% mutation score).
### Entre las técnicas automáticas

La que más mutantes detectó fue EvoSuite con repOK() y DeterministicRandom: 65%
  de mutation score y 91% de test strength, frente a 47% y 81% de Randoop con
  repOK(). Las variantes de EvoSuite sin DeterministicRandom cubren más código
  (72% y 71% de líneas), pero con menor mutation score (57% y 50%).
### Como técnica de *bug finding*

La mejor fue EvoSuite con repOK() y DeterministicRandom: 77% de líneas, 73% de ramas, 76% de mutation score y 91% de test strength, frente a 72%, 61%, 56% y 86% de Randoop con repOK(). Sin DeterministicRandom, en cambio, EvoSuite superaba a Randoop con repOK() en cobertura (76% / 72%) pero quedaba por debajo en test strength (68%).

Las tres técnicas son complementarias: EvoSuite/Randoop
  son útiles para sumar cobertura y casos límite rápido y sin esfuerzo
  manual, mientras que el fuzzer es mejor para validar el programa de
  extremo a extremo y su manejo de entradas. En nuestras corridas el fuzzer
  fue el que encontró bugs nuevos, y entre los generadores de tests el mejor
  mutation score fue el de EvoSuite con repOK() y DeterministicRandom.

El fuzzer es cualitativamente distinto a EvoSuite/Randoop: en vez de maximizar cobertura de código a nivel de unidad, ejercita el programa completo a través de su interfaz real (stdin del CLI), con secuencias largas de interacciones que pueden disparar bugs de integración (por ejemplo, un repOK() roto tras muchos movimientos encadenados) que un test unitario difícilmente reproduciría. EvoSuite y Randoop también prueban secuencias de llamadas a métodos, pero sobre las clases directamente, no una sesión de juego a través del CLI. Con movimientos aleatorios no encontró fallas; al generar y mutar tableros de entrada encontró los 3 bugs descriptos arriba.

##### En conjunto

Las tres técnicas son complementarias: EvoSuite/Randoop son mejores para maximizar cobertura de código rápido y sin esfuerzo manual, mientras que el fuzzer es mejor para validar el programa de extremo a extremo y su manejo de entradas. En nuestras corridas el fuzzer fue el que encontró bugs nuevos, y entre los generadores de tests el mejor resultado fue el de EvoSuite con repOK() y DeterministicRandom.

## REPORT PARA EL ASSIGNMENT 4.

### Assignment 4 — Invariantes definidos por daikon

Estos tests solo fueron ejecutados sobre los tests manuales

#### Cell

| Invariante | Dónde | Clasificación |
|---|---|---|
| `this.value >= 0` | `OBJECT` | Correcta y útil |
| `this.value == orig(value)` | `Cell(int):::EXIT` | Correcta y útil |
| `(this.value == 0) <==> (return == true)` | `isEmpty():::EXIT` | Correcta y útil |
| `this.value == other.value` | `mergeWith:::ENTER` | Correcta y útil |
| `return >= 0` / `return == this.value` | `getValue():::EXIT` | Correcta pero trivial |
| `this.value == 2` | `mergeWith:::ENTER` y `canMergeWith` con `return == true` | Demasiado fuerte |
| `return.value == 4` | `mergeWith:::EXIT` | Falsa |
| `this.value one of { 0, 2, 4 }` | `equals`, `toString` | Falsa |

#### Board

| Invariante | Dónde | Clasificación |
|---|---|---|
| `this.size == size(this.grid[])` | `OBJECT` | Correcta y útil |
| `this.grid != null`, `this.grid[]` elements `!= null` | `OBJECT` | Correcta y útil |
| `row >= 0`, `col >= 0`, `row <= size-1`, `col <= size-1` | `getCell:::ENTER` | Correcta y útil |
| `return != null` | `getCell:::EXIT` | Correcta y útil |
| `this.score == return` | `getScore():::EXIT` | Correcta pero trivial |
| `this.score one of { 0, 4 }` | `OBJECT` | Falsa |
| `this.score % this.size == 0` | `OBJECT` | Falsa |
| `this.size one of { 2, 4, 5 }` | `OBJECT` | Demasiado fuerte |
| `randomGeneration.getClass() == MathRandom` | `OBJECT` | Falsa |
| `DEFAULT_SIZE >= this.score`, `WINNING_VALUE > this.size` | `OBJECT` | Falsa |

#### Ampliación de la traza (punto 3.3)

Primero se infirió con `BoardTest` y `CellTest` solamente (`daikon-output.txt`). Después se amplió la traza con los tests de EvoSuite (`Board_ESTest`, `Cell_ESTest`) y los de Randoop (`RegressionTest0`), sin `MainCLITest` (`daikon-output-completo.txt`). Se excluyeron `Board_ESTest#test25` y `RegressionTest0#test45`, `test49` y `test54`, porque crean tableros enormes (de 633 x 633 hasta 2048 x 2048) y hacen inviable la traza.

| Invariante | Traza chica | Traza completa | Qué pasó |
|---|---|---|---|
| `this.score one of { 0, 4 }` (`Board:::OBJECT`) | Aparece, falsa | Desaparece | Se corrigió al ver más puntajes |
| `this.size one of { 2, 4, 5 }` (`Board:::OBJECT`) | Aparece, demasiado fuerte | Desaparece | Se corrigió al ver más tamaños |
| `this.score >= 0` (`Board:::OBJECT`) | No aparece | Aparece, correcta y útil | Antes la tapaba el `one of`; es parte de `repOK()` |
| `this.size >= 1` (`Board:::OBJECT`) | No aparece | Aparece, correcta y útil | Antes la tapaba el `one of`; es parte de `repOK()` |
| `this.value == 2` (`mergeWith`, `canMergeWith`) | Aparece, falsa | Desaparece | Ahora se mergean 1, 2 y 4 |
| `return.value == 4` (`mergeWith:::EXIT`) | Aparece, falsa | Reemplazada por `this.value < return.value` y `return.value % this.value == 0` | Más cerca de la regla real (`2 * value`) |
| `randomGeneration.getClass() == MathRandom` (`Board:::OBJECT`) | Aparece, falsa | Desaparece | Aparecen los `DeterministicRandom` |
| `this.score % this.size == 0` (`Board:::OBJECT`) | Aparece, falsa | Sigue, falsa | Coincidencia numérica |
| `WINNING_VALUE > this.score` (`Board:::OBJECT`) | Aparece, falsa | Sigue, falsa | El puntaje puede superar 2048 |
| `this.value is a power of 2` (`Cell:::OBJECT`) | No aparece | No aparece | Solo sale en `repOK()` con `value >= 2` |
| `this.value one of { 1, 2, 4 }` (`mergeWith:::ENTER`) | No aparece | Aparece | Muestra que hay tests con `Cell(1)` |

Ampliar la traza sacó varias invariantes falsas, pero no todas, y dejó aparecer invariantes correctas que antes estaban tapadas. Lo que no se resolvió con más tests es lo que depende de la forma de la propiedad (por ejemplo, la disyunción `value == 0 || value es potencia de 2`) y no de los datos.

### Fase 4: Comparación

#### 4.1 Daikon contra `repOK()`

Lo primero que miramos fue qué parte de nuestros `repOK()` volvió a aparecer sola en la salida de Daikon. Con la traza completa, casi todo lo "fácil" está:

| `repOK()` | Lo que infirió Daikon |
|---|---|
| `Cell`: `value >= 0` | `this.value >= 0` |
| `Board`: `size > 0` | `this.size >= 1` |
| `Board`: `score >= 0` | `this.score >= 0` |
| `Board`: `grid != null` | `this.grid != null` |
| `Board`: `grid.length == size` | `this.size == size(this.grid[])` |
| `Board`: ninguna celda es `null` | `this.grid[] elements != null` |

Un detalle que nos llamó la atención: con la traza chica (solo `BoardTest` y `CellTest`) `size > 0` y `score >= 0` no aparecían. Daikon había visto `score` valiendo siempre 0 o 4 y `size` valiendo 2, 4 o 5, y se quedó con esos `one of { ... }`, que son más fuertes y esconden a los otros dos. Recién al sumar los tests de EvoSuite y Randoop, con más puntajes y más tamaños, los `one of` se cayeron y aparecieron las condiciones generales.

Lo que Daikon **no** encontró es justamente lo más interesante de nuestro `repOK()`:

- **Que el valor de una celda sea 0 o una potencia de 2.** Es una disyunción, y los templates de Daikon son propiedades simples, no combinaciones con "o". Lo más cerca que llegó fue `this.value is a power of 2` en el punto de `repOK()` donde ya sabe que `value >= 2`. En `Cell:::OBJECT` solo quedó `value >= 0`.
- **Que cada fila del tablero tenga largo `size`.** Daikon ve el largo de la dimensión externa de `grid[][]`, pero no el de cada fila.
- **Que cada celda cumpla su propio `repOK()`.** Es una propiedad sobre todos los elementos de una estructura anidada, y eso queda fuera de lo que Daikon sabe expresar.

Hay dos cosas que Daikon infirió y que **no están** en nuestros `repOK()`:

1. `this.randomGeneration != null` en `Board:::OBJECT`. Es verdadera de verdad: el constructor `Board(int, IRandom)` tira `IllegalArgumentException` si el generador es `null`. Pero `Board.repOK()` no lo chequea. Es un invariante correcto y útil que nos faltaba, y lo agregamos (ver más abajo).
2. `this.value one of { 1, 2, 4 }` en `mergeWith:::ENTER`. No es un invariante para agregar, pero muestra algo: algún test construía `Cell(1)`, y el constructor lo aceptaba porque 1 es potencia de 2. En el juego los valores son 0, 2, 4, 8..., así que el 1 era un valor que el programa dejaba pasar pero que no debería existir.

**Cambios en `repOK()`.** A partir de lo que mostró Daikon actualizamos `Board.repOK()`: ahora también devuelve `false` si `randomGeneration == null`. Es exactamente el invariante `this.randomGeneration != null` que Daikon infirió y que el constructor ya exigía, pero que el `repOK()` no verificaba. Con esto, el `repOK()` queda alineado con lo que el constructor garantiza, y las llamadas a `assert repOK()` ahora detectan un `Board` con generador nulo en cualquier punto, no solo al construirlo.

```java
if (randomGeneration == null) {
    return false;
}
```

Después del cambio corrimos toda la suite (`mvn clean test`, 202 tests entre manuales, EvoSuite y Randoop) y siguen pasando todos.

El otro hallazgo, el de `Cell(1)`, también lo corregimos: el constructor y el `repOK()` de `Cell` ahora exigen que el valor sea 0 o una potencia de 2 mayor que 1, y agregamos un test en `CellTest`. Como los tests generados que usaban `Cell(1)` dejaban de pasar, volvimos a correr EvoSuite y Randoop (registro en `reportes/7_cell1-fix-record/`). La comparación final del Assignment 3 se midió después de esta corrección.

#### 4.2 Daikon contra los otros oráculos

Después de cuatro assignments tenemos cinco fuentes de oráculos, y para este programa en particular se comportaron distinto:

| Fuente | Cómo se produce | Qué nos aportó acá |
|---|---|---|
| Aserciones manuales | A mano | Lo más preciso y con sentido de dominio (`BoardTest`, `CellTest`) |
| `repOK()` | A mano | Reutilizable y siempre chequeado. Es lo único que expresa la potencia de 2 y la forma de la grilla |
| Randoop | Observa una corrida | Aserciones de regresión que dicen "esto fue lo que pasó", sin explicar por qué |
| EvoSuite | Evoluciona para cubrir código | Mucha cobertura, pero también estilo regresión |
| Daikon | Infiere de muchas corridas | Pre y postcondiciones de método casi gratis, y un chequeo que a nosotros se nos había pasado |

Para este programa, lo que más nos sirvió como oráculo fue `repOK()` junto con las aserciones manuales. Son los que dicen cosas con significado, y los que se animan a afirmar propiedades que ninguna ejecución observada alcanza a mostrar.

Daikon quedó en un lugar interesante, como complemento. Sacar contratos de método a partir de los tests existentes fue barato y varios salieron bien (`isEmpty` es verdadero si y solo si `value == 0`, `getCell` exige `0 <= row, col < size`, `mergeWith` exige `this.value == other.value`). Y además sirvió para **cuestionar** nuestro `repOK()`: encontró un chequeo que faltaba y puso en evidencia el caso `Cell(1)`.

Su límite es que todo lo que dice depende de la traza. Con los tests manuales solos infirió cosas que son verdad en esas corridas y falsas en el juego, como `score one of { 0, 4 }` o `this.value == 2` en `mergeWith`. Ampliar la traza ayudó, pero no resolvió todo: `WINNING_VALUE > this.score` sigue apareciendo, y es falso porque el puntaje puede pasar de 2048. Hay que leer la salida de Daikon con ojo crítico, no usarla como especificación.

Un último dato práctico: los tests generados automáticamente fueron un obstáculo para trazar. Algunos de Randoop y de EvoSuite construyen tableros de entre 97 x 97 y 2048 x 2048 celdas, y como Chicory vuelca el estado completo en cada llamada, la traza llegaba a cientos de megas y los tests se colgaban. Tuvimos que excluir cuatro tests para poder trabajar.

##### Phase 4.2 — Comparación de todas las fuentes de oráculos

| Fuente | Cómo se producen los oráculos | Fortalezas | Debilidades |
|---|---|---|---|
| Aserciones manuales | Se escriben a mano según la especificación. | Precisas y significativas. | Requieren tiempo y pueden omitir casos. |
| `repOK()` | Se escribe a mano y se comprueba durante la ejecución. | Reutilizable y se verifica continuamente. | Tiene las mismas limitaciones que las aserciones manuales. |
| Aserciones de regresión de Randoop | Se ejecutó `scripts-configs/runRandoop.sh`, usando Maven, las clases compiladas y `randoop-all-4.3.4.jar`. Randoop generó secuencias de llamadas y guardó los valores observados como aserciones. Se compararon dos variantes: **sin `repOK()`** y **con `repOK()` como contrato**, que Randoop toma de la anotación `@CheckRep`. Para la variante sin `repOK()` (`scripts-configs/runRandoop.sh sin-repok`) se genera sobre una copia del código sin esa anotación y además se omite el método. | Automáticas y exploran muchos casos. | Frágiles y no necesariamente significativas. |
| Aserciones de EvoSuite | Se ejecutó `scripts-configs/runEvosuite.sh` con EvoSuite 1.0.6. Generó y mutó tests para maximizar la cobertura. Se probaron tres variantes: **sin `repOK()`**, **con `repOK()` como oráculo adicional** y **con `repOK()` y `DeterministicRandom`**. | Automáticas y con buena cobertura. | Suelen ser de regresión y dependen de la calidad de `repOK()`. |
| Invariantes de Daikon | Se instrumentó el programa con Chicory y se generaron trazas `.dtrace`; luego `daikon.jar` infirió invariantes a partir de varias ejecuciones. **Daikon no usó `repOK()` para generar sus invariantes**: sus resultados se compararon con `repOK()` después. | Generalizan el comportamiento observado. | Dependen de la calidad de la traza y pueden ser falsas. |

###### ¿Qué técnica produjo los oráculos más útiles para este programa?

Para este programa, **los oráculos más útiles fueron `repOK()` junto con las aserciones manuales**: expresan la intención del juego, incluidas propiedades que Daikon no pudo inferir, como la potencia de 2 o la forma de la grilla. **Daikon** fue un buen complemento: infirió contratos de método a bajo costo y detectó un chequeo que faltaba en `repOK()`, pero sus invariantes dependen de la traza y algunos son falsos. **EvoSuite** con `DeterministicRandom` fue el generador que más mutantes detectó, y Randoop fue útil para explorar casos límite, aunque las aserciones de regresión de ambos son frágiles.
