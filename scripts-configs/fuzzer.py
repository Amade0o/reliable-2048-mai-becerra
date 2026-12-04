"""
Fuzzer for the Reliable 2048 CLI.

Structure follows the Fuzzing Book (Zeller et al.):
  https://www.fuzzingbook.org/

A Fuzzer generates inputs; a Runner executes the program under test and
classifies the outcome.  The two are kept separate so that different fuzzers
can be combined with the same runner, and vice-versa.
"""

import subprocess
import random
from typing import Tuple

# ---------------------------------------------------------------------------
# Outcome constants  (mirrors the Fuzzing Book convention)
# ---------------------------------------------------------------------------

PASS = "PASS"       # program exited normally, no errors reported
FAIL = "FAIL"       # program signalled a bug (non-zero exit, assertion error)
UNRESOLVED = "UNRESOLVED"  # e.g. timeout or unexpected error in the runner

# ---------------------------------------------------------------------------
# Valid input alphabet
# ---------------------------------------------------------------------------

KEYS = ['a', 's', 'w', 'd']   # left, down, up, right
QUIT = 'q'                     # graceful exit

# ---------------------------------------------------------------------------
# Runner
# ---------------------------------------------------------------------------

class Runner:
    """Runs the program under test and returns (output, outcome)."""

    def run(self, inp: str) -> Tuple[subprocess.CompletedProcess, str]:
        raise NotImplementedError


class CLIRunner(Runner):
    """
    Runs the 2048 CLI as a subprocess, feeding `inp` to its stdin.

    Returns a (CompletedProcess, outcome) pair where outcome is one of
    PASS, FAIL, or UNRESOLVED.
    """

    COMMAND = ['java', '-ea', '-cp', './target/classes', 'ar.edu.unrc.game2048.MainCLI']
    TIMEOUT = 10  # seconds

    def run(self, inp: str) -> Tuple[subprocess.CompletedProcess, str]:
        try:
            result = subprocess.run(
                self.COMMAND,
                input=inp,
                capture_output=True,
                text=True,
                timeout=self.TIMEOUT
            )
        except subprocess.TimeoutExpired:
            return None, UNRESOLVED

        if result.returncode != 0 or result.stderr:
            return result, FAIL

        return result, PASS


# ---------------------------------------------------------------------------
# Fuzzer base class
# ---------------------------------------------------------------------------

class Fuzzer:
    """Base class: subclasses implement fuzz() to produce one input string."""

    def fuzz(self) -> str:
        """Return a single fuzzed input string."""
        raise NotImplementedError

    def run(self, runner: Runner) -> Tuple[subprocess.CompletedProcess, str]:
        """Fuzz once and run the result through *runner*."""
        return runner.run(self.fuzz())

    def runs(self, runner: Runner, trials: int = 10):
        """Fuzz *trials* times and return a list of (result, outcome) pairs."""
        return [self.run(runner) for _ in range(trials)]


# ---------------------------------------------------------------------------
# RandomFuzzer
# ---------------------------------------------------------------------------

class RandomFuzzer(Fuzzer):
    """
    Generates a random sequence of game moves followed by a quit command.

    Parameters
    ----------
    min_length : int
        Minimum number of move keys in the sequence.
    max_length : int
        Maximum number of move keys in the sequence.
    """

    def __init__(self, min_length: int = 10, max_length: int = 50):
        self.min_length = min_length
        self.max_length = max_length

    def fuzz(self) -> str:
        """
        TODO: Implement this method.

        Return a string representing a sequence of moves for the 2048 CLI.
        Each key must be on its own line (followed by '\\n').
        The sequence must end with the quit key ('q') on its own line.

        Use `self.min_length` and `self.max_length` to decide how many moves
        to generate, and pick keys randomly from the KEYS list.

        Example output for a sequence of 3 moves:
            'w\\na\\nd\\nq\\n'
        """

        

        length = random.randint(self.min_length, self.max_length)
        moves = []
        for _ in range(length):
            moves.append(random.choice(KEYS))
        moves.append('q')

        return '\n'.join(moves) + '\n'

# ---------------------------------------------------------------------------
# GrammarFuzzer: genera el String para el constructor Board(int, String)
# ---------------------------------------------------------------------------

class GrammarFuzzer(Fuzzer):
    """
    Genera tableros válidos según esta gramática (n = size):

        board ::= row (";" row){n-1}
        row   ::= cell ("," cell){n-1}
        cell  ::= "0" | "2" | "4" | ... | "2048"
    """

    # "0" (vacía) y las potencias de 2 desde 2 hasta 2048 (máximo permitido)
    CELLS = ['0', '2', '4', '8', '16', '32', '64', '128', '256', '512', '1024']

    def __init__(self, size: int = 4):
        self.size = size

    def cell(self) -> str:
        return random.choice(self.CELLS)

    def row(self) -> str:
        return ','.join(self.cell() for _ in range(self.size))

    def fuzz(self) -> str:
        return ';'.join(self.row() for _ in range(self.size))


class BoardRunner(CLIRunner):
    """
    Ejecuta MainCLI eligiendo "tablero manual" (Y) y le pasa por stdin:
        Y / <size> / <tablero> / <movimientos...> / q
    """

    def __init__(self, size: int = 4):
        self.size = size
        self.moves = RandomFuzzer()

    def run(self, board: str):
        inp = "Y\n" + str(self.size) + "\n" + board + "\n" + self.moves.fuzz()
        return super().run(inp)

class DefaultBoardRunner(CLIRunner):
    """Elige tablero aleatorio (N) y le pasa los movimientos."""

    def run(self, moves: str):
        return super().run("N\n" + moves)

# ---------------------------------------------------------------------------
# Mutator: rompe un tablero válido para obtener tableros (probablemente) inválidos
# ---------------------------------------------------------------------------

class Mutator:
    """Con 20% de probabilidad aplica UNA mutación de un caracter (insertar, borrar o reemplazar)."""

    PROBABILITY = 0.2

    ALPHABET = '0123456789,;- +x'   # sin salto de línea: rompería el stdin

    def insert(self, s: str) -> str:
        pos = random.randint(0, len(s))
        return s[:pos] + random.choice(self.ALPHABET) + s[pos:]

    def delete(self, s: str) -> str:
        if not s:
            return s
        pos = random.randrange(len(s))
        return s[:pos] + s[pos + 1:]

    def replace(self, s: str) -> str:
        if not s:
            return s
        pos = random.randrange(len(s))
        return s[:pos] + random.choice(self.ALPHABET) + s[pos + 1:]

    def mutate(self, s: str) -> str:
        if random.random() < self.PROBABILITY:
            s = random.choice([self.insert, self.delete, self.replace])(s)
        return s


def is_valid_board(board: str, size: int) -> bool:
    """Oráculo: dice si `board` cumple la gramática (size filas, size celdas, 0 o potencia de 2 mayor que 1)."""
    rows = board.split(';')
    if len(rows) != size:
        return False
    for row in rows:
        cells = row.split(',')
        if len(cells) != size:
            return False
        for cell in cells:
            if not cell.isdigit():
                return False
            value = int(cell)
            if value != 0 and (value == 1 or value & (value - 1) != 0):
                return False
    return True


# ---------------------------------------------------------------------------
# Arnés de mutación: ¿el programa rechaza lo inválido y acepta lo válido, sin crashear?
# ---------------------------------------------------------------------------

REJECT_MESSAGE = "Invalid board"   # lo que MainCLI imprime al rechazar un tablero


def mutation_main(trials: int = 100, size: int = 4):
    grammar = GrammarFuzzer(size)
    mutator = Mutator()
    runner = CLIRunner()
    problems = 0

    for i in range(trials):
        board = mutator.mutate(grammar.fuzz())
        result, outcome = runner.run("Y\n" + str(size) + "\n" + board + "\nq\n")

        if outcome != PASS:
            problem = f"{outcome} (crash o timeout): {result.stderr.strip()[:150] if result else ''}"
        else:
            rejected = REJECT_MESSAGE in result.stdout
            valid = is_valid_board(board, size)
            if rejected and valid:
                problem = "rechazó un tablero válido"
            elif not rejected and not valid:
                problem = "aceptó un tablero inválido"
            else:
                continue

        problems += 1
        print(f"[{i + 1}] {problem}\n    tablero: {board!r}")

    print(f"\n{problems} problemas en {trials} pruebas")


# ---------------------------------------------------------------------------
# Main: run the fuzzer and report results
# ---------------------------------------------------------------------------

def main(runner: Runner, fuzzer: Fuzzer):
    trials = 20
    outcomes = {PASS: 0, FAIL: 0, UNRESOLVED: 0}

    print(f"Running {trials} fuzzing trials...\n")

    for i in range(trials):
        inp = fuzzer.fuzz()
        result, outcome = runner.run(inp)

        outcomes[outcome] += 1

        print(f"--- Trial {i + 1:>3} | {outcome} ---")
        print(f"Input : {inp.replace(chr(10), ' ').strip()}")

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


if __name__ == "__main__":
    import sys
    mode = sys.argv[1] if len(sys.argv) > 1 else ""
    if mode == "mutate":
        mutation_main()
    elif mode == "moves":
        main(DefaultBoardRunner(), RandomFuzzer())
    else:
        main(BoardRunner(4), GrammarFuzzer(4))
