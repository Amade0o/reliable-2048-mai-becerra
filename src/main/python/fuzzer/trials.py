from .generators import BoardFuzzer, Fuzzer, MoveFuzzer
from .mutation import BoardMutator, is_valid_board
from .runners import (
    FAIL, PASS, UNRESOLVED,
    CLIRunner, DefaultBoardRunner, ManualBoardRunner, Runner,
)


def fuzz_moves(trials: int = 20):
    run_trials(DefaultBoardRunner(), MoveFuzzer(), trials)


def fuzz_boards(size: int = 4, trials: int = 20, cells=None, move=None):
    fuzzer = BoardFuzzer(size)
    if cells is not None:
<<<<<<< HEAD
=======
        # La gramática sortea cada casilla entre los valores pasados con --cell.
>>>>>>> aec3ab339a5ad3c1785c1246fe7d06ce2fc60ea2
        fuzzer.CELL_VALUES = [str(cell) for cell in cells]
    run_trials(ManualBoardRunner(size, move), fuzzer, trials)


def run_trials(runner: Runner, fuzzer: Fuzzer, trials: int = 20):
    outcomes = {PASS: 0, FAIL: 0, UNRESOLVED: 0}
    print(f"Running {trials} fuzzing trials...\n")

    # Cada prueba genera una entrada nueva y el runner se la pasa al juego Java.
    for trial_number in range(1, trials + 1):
        game_input = fuzzer.fuzz()
        result, outcome = runner.run(game_input)
        # Este contador alimenta el resumen final de PASS, FAIL y UNRESOLVED.
        outcomes[outcome] += 1

        print(f"--- Trial {trial_number:>3} | {outcome} ---")
        display_input = game_input.replace("\n", " ").strip()
        print(f"Input : {display_input}")
        if result is not None:
            print(f"Exit  : {result.returncode}")
            if result.stdout:
                print(f"Output: {result.stdout.strip()}")
            if result.stderr:
                print(f"Stderr: {result.stderr.strip()}")
        print()

    print("=" * 50)
    print("Summary:")
    for outcome, count in outcomes.items():
        print(f"  {outcome:<12}: {count}/{trials}")


def fuzz_board_mutations(trials: int = 100, size: int = 4):
    board_fuzzer = BoardFuzzer(size)
    mutator = BoardMutator()
    runner = CLIRunner()
    problem_count = 0

    for trial_number in range(1, trials + 1):
        board = mutator.mutate_board(board_fuzzer.generate_board())
        result, outcome = runner.run(f"Y\n{size}\n{board}\nq\n")

        if outcome != PASS:
            error_message = result.stderr.strip()[:150] if result else ""
            problem = f"{outcome} (crash o timeout): {error_message}"
        else:
            # Comparamos la decisión del juego con la del validador de tableros.
            rejected = "Invalid board" in result.stdout
            valid = is_valid_board(board, size)
            if rejected and valid:
                problem = "rechazó un tablero válido"
            elif not rejected and not valid:
                problem = "aceptó un tablero inválido"
            else:
                continue

        problem_count += 1
        print(f"[{trial_number}] {problem}\n    tablero: {board!r}")

    print(f"\n{problem_count} problemas en {trials} pruebas")
