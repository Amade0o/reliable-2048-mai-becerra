## 1. MainCLI crasheaba con tableros inválidos
Cualquier tablero inválido (filas de menos, celdas que no son potencia de 2, texto raro, tamaño no numérico) tiraba una excepción sin capturar y el programa moría con stack trace. Era el 99% de las pruebas inválidas.

**Arreglo:** `MainCLI` captura `IllegalArgumentException` (incluye `NumberFormatException`), imprime `Invalid board: <mensaje>` y termina. (Arnés)

## 2. Board aceptaba celdas con signo `+`
`+32` pasaba como celda válida porque `Integer.parseInt` acepta el `+`.

**Arreglo:** `Board(int, String)` exige que cada celda cumpla `[0-9]+`.

## 3. Board aceptaba comas o `;` de más al final
Un tablero como `...,0;` o una fila terminada en `,` se aceptaba, porque `split` de Java descarta los vacíos del final.

**Arreglo:** se usa `split(..., -1)` para que cuenten.

## Nota
Los errores 2 y 3 aparecieron recién después de arreglar el 1, porque antes el crash los tapaba.


## 4. Dos fusiones desbordaban el puntaje

En un tablero 2×2 lleno de fichas de 536870912, mover a la izquierda debería sumar 2147483648 puntos. Con aserciones activadas se producía un `AssertionError`; al desactivarlas aparecía un puntaje de −2147483648.

**Arreglo:** el campo `Board.score` y el retorno de `Board.getScore()` pasaron a `long`. Así, `Board.move()` acumula los puntos en 64 bits. Se verificó el resultado en la CLI y se agregó un test de regresión. El testigo, las corridas previas y las cuatro verificaciones posteriores están en [Pruebas del generador de tableros](gramatica/pruebas-gramatica.md).

## 5. La fusión de dos fichas de 2³⁰ desbordaba el valor de la ficha

El Trial 52 de la corrida manual y el caso dirigido de 2×2 fallaron en `Cell.mergeWith()`. Al duplicar 1073741824 en un `int`, el constructor recibía −2147483648. Esto ocurría antes de sumar los puntos.

**Arreglo:** el campo `Cell.value` pasó a `long`, por lo que `Cell.mergeWith()` calcula `this.value * 2` en 64 bits. También se actualizaron el constructor `Cell(long value)`, el retorno de `getValue()`, la variable de validación en `repOK()` y la lectura del tablero con `Long.parseLong()`. Se verificó que dos fusiones produzcan dos fichas de 2147483648 y un puntaje total de 4294967296. Las corridas comparativas están en [Pruebas del generador de tableros](gramatica/pruebas-gramatica.md).
