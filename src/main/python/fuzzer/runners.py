import subprocess

from .generators import MoveFuzzer


PASS = "PASS"
FAIL = "FAIL"
UNRESOLVED = "UNRESOLVED"


class Runner:
    def run(self, game_input: str):
        raise NotImplementedError


class CLIRunner(Runner):
    # -ea activa las aserciones de Java para detectar violaciones de invariantes.
    COMMAND = ["java", "-ea", "-cp", "./target/classes", "ar.edu.unrc.game2048.MainCLI"]
    TIMEOUT = 10

    def run(self, game_input: str):
        try:
            # Envía la entrada a Java
            result = subprocess.run(
                self.COMMAND,
                input=game_input,
                capture_output=True,
                text=True,
                timeout=self.TIMEOUT,
            )
        except subprocess.TimeoutExpired:
            # Al vencer el tiempo, la prueba queda sin un resultado concluyente.
            return None, UNRESOLVED

        if result.returncode != 0 or result.stderr:
            return result, FAIL
        return result, PASS


class ManualBoardRunner(CLIRunner):
    def __init__(self, size: int = 4, move=None):
        self.size = size
        self.move = move
        self.move_fuzzer = MoveFuzzer()

    # Carga tablero y genera movimientos
    def run(self, board: str):
        moves = self.move_fuzzer.generate_moves() if self.move is None else f"{self.move}\nq\n"
        result, outcome = super().run(f"Y\n{self.size}\n{board}\n{moves}")
<<<<<<< HEAD
=======
        # La CLI puede salir con código 0 aun si rechaza el tablero o no imprime el puntaje final.
>>>>>>> aec3ab339a5ad3c1785c1246fe7d06ce2fc60ea2
        if outcome == PASS and ("Invalid board" in result.stdout or "Final score:" not in result.stdout):
            outcome = FAIL
        return result, outcome


class DefaultBoardRunner(CLIRunner):
    # Usa tablero generado por Java
    def run(self, moves: str):
        return super().run("N\n" + moves)
