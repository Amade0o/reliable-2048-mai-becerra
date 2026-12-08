import sys

from .trials import fuzz_board_mutations, fuzz_boards, fuzz_moves


def main():
    mode = sys.argv[1] if len(sys.argv) > 1 else ""
    if mode == "mutate":
        fuzz_board_mutations()
    elif mode == "moves":
        fuzz_moves()
    else:
        fuzz_boards()


if __name__ == "__main__":
    main()
