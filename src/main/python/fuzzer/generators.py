import random


class Fuzzer:
    """Genera una entrada que un runner puede ejecutar contra el juego."""

    def fuzz(self) -> str:
        raise NotImplementedError

    def run(self, runner):
        return runner.run(self.fuzz())

    def runs(self, runner, trials: int = 10):
        return [self.run(runner) for _ in range(trials)]


class MoveFuzzer(Fuzzer):
    MOVE_KEYS = ["a", "s", "w", "d"]

    def __init__(self, min_length: int = 10, max_length: int = 50):
        self.min_length = min_length
        self.max_length = max_length

    def generate_moves(self) -> str:
        move_count = random.randint(self.min_length, self.max_length)
        commands = [random.choice(self.MOVE_KEYS) for _ in range(move_count)]
        commands.append("q")
        return "\n".join(commands) + "\n"

    def fuzz(self) -> str:
        return self.generate_moves()


class BoardFuzzer(Fuzzer):
    CELL_VALUES = ["0", "2", "4", "8", "16", "32", "64", "128", "256", "512", "1024"]

    def __init__(self, size: int = 4):
        self.size = size

    def _generate(self, start: str) -> str:
        #Traductor
        grammar = {
            "<inicio>": "<tablero>",
            "<tablero>": " ; ".join(["<fila>"] * self.size),
            "<fila>": " , ".join(["<celda>"] * self.size),
            "<celda>": self.CELL_VALUES,
        }

        def expand(symbol):
            #Casos base
            if symbol == "<celda>":
                return random.choice(grammar["<celda>"])

            if symbol not in grammar:
                return symbol

            result = ""
            parts = grammar[symbol].split() 
            for part in parts:
                result += expand(part)
            return result

        return expand(start)

    def generate_board(self) -> str:
        return self._generate("<inicio>")

    def fuzz(self) -> str:
        return self.generate_board()


class GameFuzzer(Fuzzer):
    """Genera una partida completa: la entrada que MainCLI lee desde la consola.

    Con tablero_manual=True arma un tablero inicial de tamaño y valores variables:
    desde 4x4 sin tamaño máximo (los chicos son mucho más frecuentes), con
    potencias de 2 de hasta 2^29.
    """

    def __init__(self, tablero_manual: bool = False):
        self.tablero_manual = tablero_manual

    def fuzz(self) -> str:
        moves = MoveFuzzer().fuzz()
        if not self.tablero_manual:
            return "N\n" + moves

        size = int(4 * random.paretovariate(1))
        board = BoardFuzzer(size)
        max_exponent = random.randint(1, 29)
        board.CELL_VALUES = ["0"] + [str(2**k) for k in range(1, max_exponent + 1)]
        return f"Y\n{size}\n{board.fuzz()}\n{moves}"
