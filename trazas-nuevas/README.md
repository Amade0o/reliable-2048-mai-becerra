# Invariantes inferidos por Daikon

Resumen de [invariantes.txt](invariantes.txt), obtenido a partir de:

- Tests manuales (`BoardTest`, `CellTest`)
- 2.172 tests de Randoop (5 minutos, tableros de cualquier tamaño, hasta 1 segundo por llamada), en [randoop/](randoop/)
- 100 partidas del fuzzer de movimientos sobre un tablero 4×4
- 99 partidas sobre tableros construidos por el fuzzer: de 4×4 en adelante (el mayor, 97×97) y con valores de hasta 2²⁹. Se descartó una partida por pasar los 2 minutos

## Hallazgo: el puntaje se desborda

En una partida sobre un tablero con fichas muy grandes, el puntaje pasó de 1.531.098.016 a **-1.690.127.456**: `score` es un `int` y la suma en [`Board.move`](../src/main/java/ar/edu/unrc/game2048/Board.java#L369) se desborda.

Por eso Daikon **ya no informa `score >= 0` como invariante de la clase**, aunque `repOK()` lo exige. Con las aserciones activadas, ese `repOK()` falla y el juego se corta. Solo se alcanzó partiendo de un tablero construido, con valores muy por encima de los de una partida normal.

### También se desborda el valor de `Cell`

Con el nuevo fuzzer, que llega a fichas de 2³⁰, Daikon **tampoco infirió `value >= 0` para `Cell`**. Al fusionar dos fichas de 2³⁰, `Cell.mergeWith` duplica el valor en un `int` y obtiene −2.147.483.648, por lo que una muestra con valor negativo falsificó el invariante. Con las trazas anteriores (fichas de hasta 2²⁹, cuya fusión da 2³⁰ y todavía entra en un `int`) ese invariante sobrevivía, así que no se veía el desborde.

## Cómo reproducirlo

```bash
bash trazas-nuevas/correr.sh    # traza con Chicory y corre Daikon
```

Requiere los tests de Randoop ya compilados en `target/defensa/randoop` (un `mvn clean` los borra).

## `Cell`

**Siempre se cumple:** `value >= 0` (solo con las trazas sin fichas de 2³⁰; con el nuevo fuzzer Daikon ya no lo infiere, ver el hallazgo de arriba)

| Método | Aserción | En palabras |
|---|---|---|
| `Cell(value)` | requiere `value >= 0`; asegura `this.value == value` | Guarda el valor recibido |
| `getValue()` | `return == value` | Devuelve el valor sin modificarlo |
| `isEmpty()` | `return == true` ⇔ `value == 0` | Vacía es lo mismo que valer 0 |
| `isEmpty()` | si `return == false`: `value >= 2` y potencia de 2 | Una celda ocupada tiene una potencia de 2 |
| `canMergeWith(other)` | si `return == true`: `value == other.value`, `value >= 2` y potencia de 2 | Solo se fusionan fichas iguales y no vacías |
| `mergeWith(other)` | requiere `value == other.value` y `value >= 2` | Solo acepta fichas iguales |
| `mergeWith(other)` | `return.value == 2 * value` | **La fusión duplica el valor** |

## `Board`

**Siempre se cumple:**

- `size >= 1`
- `size == grid.length`
- `score % 4 == 0`: el puntaje es múltiplo de 4
- `grid != null` y ninguna de sus filas es `null`
- `randomGeneration != null`

| Método | Aserción | En palabras |
|---|---|---|
| `Board(size, random)` | requiere `size >= 1` y `random != null` | No hay tableros sin celdas |
| `Board(random)` | `size == 4` | El tamaño por defecto es 4 |
| Constructores nuevos | `score == 0` | Todo juego empieza sin puntos |
| `Board(other)` | `size == other.size`, `score == other.score` | La copia conserva tamaño y puntaje |
| `move`, `moveUp/Down/Left/Right` | `score >= orig(score)` | El puntaje no baja en los movimientos que terminan bien (el del desborde no termina) |
| `move`, `moveUp/Down/Left/Right` | `return == false` ⇒ `score == orig(score)` | Si nada se movió, no se suman puntos |
| `getScore()` | `return == score`, `return >= 0` | Devuelve el puntaje |
| `getSize()` | `return == size == grid.length`, `return >= 1` | Devuelve el tamaño |
| `getCell(row, col)` | requiere `0 <= row, col < size`; `return != null` | Posición válida, celda siempre presente |
| `setCell(row, col, cell)` | requiere posición válida y `cell != null`; no cambia `score` | Poner una ficha no da puntos |
| `getEmptyPositions()` | `return != null`; no cambia `score` | Siempre devuelve un conjunto |

## `Board.Position`

| Método | Aserción |
|---|---|
| Constructor | requiere `row >= 0`, `col >= 0`; los guarda sin cambios |
| `hashCode()` | `return == 31 * row + col + 961` |

## No son reglas del juego

Daikon solo informa lo que vio cumplirse en las ejecuciones:

| Inferido | Por qué no es una regla |
|---|---|
| `score != 2048` (en los movimientos) | El puntaje puede valer 2048 |
| `size < 2048`, `row < 2048`, `col < 2048` | No hay un tamaño máximo; son los tamaños que se llegaron a probar |
| `Board(size)`: `size one of { 2, 4, 5 }` | Solo lo llaman los tests manuales, con esos tres tamaños. A Randoop se le [omite](../scripts-configs/randoop-omit-methods.txt) porque usa azar real y los tests no serían repetibles |
| `isFull()`: `score one of { 0, 4, 8 }` | Se probó en muy pocas situaciones |
| `addRandomTile()` falla solo si `size == 1` | Falla con cualquier tablero lleno |
| Si un movimiento devuelve `true`, `size >= 4` | En un tablero de 2×2 o 3×3 también se pueden mover fichas |
| `Cell.hashCode()`: `value one of { 2, 4 }` | Solo lo llaman dos tests de `CellTest`, con celdas de 2 y 4. Ni los tests de Randoop ni el juego lo usan |

## Lo que Daikon no capturó

- **Cómo se mueven las fichas.** De la grilla solo registra referencias, no los valores de las celdas.
- **Que toda celda sea 0 o potencia de 2.** Lo ve por separado en algunos métodos, pero no como invariante de la clase.
