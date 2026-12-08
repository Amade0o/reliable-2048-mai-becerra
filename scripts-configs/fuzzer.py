"""Punto de entrada compatible con los comandos e imports de la práctica."""

import sys
from pathlib import Path

project_root = Path(__file__).resolve().parents[1]
sys.path.insert(0, str(project_root))

from src.main.python.fuzzer import CLIRunner, GrammarFuzzer, MoveFuzzer, RandomFuzzer, is_valid_board
from src.main.python.fuzzer.__main__ import main


if __name__ == "__main__":
    main()
