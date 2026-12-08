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

    def generate_row(self) -> str:
        cells = [random.choice(self.CELL_VALUES) for _ in range(self.size)]
        return ",".join(cells)

    def generate_board(self) -> str:
        return ";".join(self.generate_row() for _ in range(self.size))

    def fuzz(self) -> str:
        return self.generate_board()
