import argparse

from .generators import BoardFuzzer
from .trials import fuzz_board_mutations, fuzz_boards, fuzz_moves


def entero_positivo(texto):
    valor = int(texto)
    if valor < 1:
        raise argparse.ArgumentTypeError("se esperaba un entero mayor que cero")
    return valor


def leer_argumentos():
    parser = argparse.ArgumentParser(description="Ejecuta el fuzzer de 2048.")
    parser.add_argument("mode", nargs="?", choices=["boards", "moves", "mutate"], default="boards")
    parser.add_argument("--trials", type=entero_positivo, help="cantidad de pruebas")
    parser.add_argument("--size", type=entero_positivo, help="lado del tablero")
    valores = [int(valor) for valor in BoardFuzzer.CELL_VALUES]
    parser.add_argument("--cell", nargs="+", type=int, choices=valores, metavar="VALOR",
                        help="valores entre los que se sortea cada celda")
    parser.add_argument("--move", choices=["a", "s", "w", "d"], help="hacer un solo movimiento y salir")
    args = parser.parse_args()
    if args.mode != "boards" and (args.size, args.cell, args.move) != (None, None, None):
        parser.error("--size, --cell y --move corresponden al modo boards")
    return args


def main():
    args = leer_argumentos()
    if args.mode == "moves":
        fuzz_moves(trials=args.trials or 20)
    elif args.mode == "mutate":
        fuzz_board_mutations(trials=args.trials or 100)
    else:
        fuzz_boards(size=args.size or 4, trials=args.trials or 20, cells=args.cell, move=args.move)


if __name__ == "__main__":
    main()
