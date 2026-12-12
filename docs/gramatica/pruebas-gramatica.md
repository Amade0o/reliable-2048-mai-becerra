# Probar los tableros del 2048

## Correr 1.000 partidas

Desde la raíz del proyecto:

```bash
mvn -q compile && export PYTHONPATH="$PWD/src/main/python"
python3 -m fuzzer --trials 1000 > partidas.log
tail -4 partidas.log
```

El archivo `partidas.log` contiene el tablero y la salida de Java para cada partida. La gramática sortea cada ficha inicial de 4×4 entre cero y las potencias de dos desde 2 hasta 2³⁰. El arnés envía entre 10 y 50 movimientos y luego la orden de salir.

## Comparar las corridas

Para la comparación se usó la semilla 2048 en Python en ambas corridas. Así el fuzzer envía los mismos tableros y movimientos en el mismo orden. Las fichas que Java agrega durante el juego se sortean por separado. El comando habitual de arriba genera una muestra nueva.

| Versión del juego | PASS | FAIL | UNRESOLVED | Log local |
| --- | ---: | ---: | ---: | --- |
| Puntaje y ficha en `int` | 977 | 23 | 0 | `partidas-antes.log` |
| Puntaje y ficha en `long` | 1000 | 0 | 0 | `partidas-despues.log` |

Los 1.000 tableros iniciales coincidieron en orden entre ambos archivos. Las 23 fallidas de la primera tanda intentaron crear una ficha de −2147483648. El fallo del puntaje se reprodujo por separado con el caso de cuatro fichas de 536870912.

## Comprobar el puntaje

```bash
python3 -m fuzzer --trials 1 --size 2 --cell 536870912 --move a
```

Las dos fusiones generan fichas de 1073741824. Con el puntaje en `int`, la suma desbordó y el juego terminó con `AssertionError`. Con el puntaje en `long` se obtuvo `PASS` y `Final score: 2147483648`.

## Comprobar el valor de la ficha

```bash
python3 -m fuzzer --trials 1 --size 2 --cell 1073741824 --move a
```

Con fichas en `int`, la primera fusión intentó crear una ficha de −2147483648 y el juego terminó con `IllegalArgumentException`. Con fichas y puntaje en `long`, se formaron dos fichas de 2147483648 y se obtuvo `PASS` con `Final score: 4294967296`.
