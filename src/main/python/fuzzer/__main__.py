<<<<<<< HEAD
=======
# Desde la raíz del proyecto: mvn -q compile && export PYTHONPATH=src/main/python
# Jugar 100 tableros aleatorios: python3 -m fuzzer --trials 100
# Repetir el caso del puntaje: python3 -m fuzzer --trials 1 --size 2 --cell 536870912 --move a
>>>>>>> aec3ab339a5ad3c1785c1246fe7d06ce2fc60ea2
import argparse

from .generators import BoardFuzzer
from .trials import fuzz_board_mutations, fuzz_boards, fuzz_moves


def entero_positivo(texto):
    valor = int(texto)
    if valor < 1:
        raise argparse.ArgumentTypeError("se esperaba un entero mayor que cero")
    return valor


def leer_argumentos():
<<<<<<< HEAD
=======
    # Define los modos del fuzzer y las opciones de la consola, como la cantidad de pruebas
    # y la configuración del tablero. Valida los valores y las combinaciones antes de ejecutar el modo elegido.
>>>>>>> aec3ab339a5ad3c1785c1246fe7d06ce2fc60ea2
    parser = argparse.ArgumentParser(description="Ejecuta el fuzzer de 2048.")
    parser.add_argument("mode", nargs="?", choices=["boards", "moves", "mutate"], default="boards")
    parser.add_argument("--trials", type=entero_positivo, help="cantidad de pruebas")
    parser.add_argument("--size", type=entero_positivo, help="lado del tablero")
    valores = [int(valor) for valor in BoardFuzzer.CELL_VALUES]
    parser.add_argument("--cell", nargs="+", type=int, choices=valores, metavar="VALOR",
                        help="valores entre los que se sortea cada celda")
    parser.add_argument("--move", choices=["a", "s", "w", "d"], help="hacer un solo movimiento y salir")
    args = parser.parse_args()
<<<<<<< HEAD
=======
    # Rechazamos las opciones que el modo elegido ignoraría al ejecutar las pruebas.
>>>>>>> aec3ab339a5ad3c1785c1246fe7d06ce2fc60ea2
    if args.mode != "boards" and (args.size, args.cell, args.move) != (None, None, None):
        parser.error("--size, --cell y --move corresponden al modo boards")
    return args


def main():
    args = leer_argumentos()
<<<<<<< HEAD
    if args.mode == "moves":
        fuzz_moves(trials=args.trials or 20)
    elif args.mode == "mutate":
        fuzz_board_mutations(trials=args.trials or 100)
    else:
=======
    # Sin indicar modo se usa boards. moves prueba movimientos y mutate altera tableros.
    # Si se omite --trials, se hacen 20 pruebas en boards y moves, o 100 en mutate.
    if args.mode == "moves":
        fuzz_moves(trials=args.trials or 20)
    elif args.mode == "mutate":
        # Este modo altera tableros generados para comprobar si el juego los valida correctamente.
        fuzz_board_mutations(trials=args.trials or 100)
    else:
        # --cell y --move permiten repetir un tablero uniforme con una jugada fija.
>>>>>>> aec3ab339a5ad3c1785c1246fe7d06ce2fc60ea2
        fuzz_boards(size=args.size or 4, trials=args.trials or 20, cells=args.cell, move=args.move)


if __name__ == "__main__":
    main()
