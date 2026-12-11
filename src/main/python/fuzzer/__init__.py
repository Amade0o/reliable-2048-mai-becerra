"""Fuzzing del tablero y de los movimientos del juego 2048."""

from .generators import BoardFuzzer as GrammarFuzzer, GameFuzzer, MoveFuzzer
from .mutation import is_valid_board
from .runners import CLIRunner

RandomFuzzer = MoveFuzzer  # Nombre usado en la consigna del Assignment 3.

__all__ = ["GrammarFuzzer", "GameFuzzer", "MoveFuzzer", "RandomFuzzer", "CLIRunner", "is_valid_board"]
