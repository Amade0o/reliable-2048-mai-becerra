import random


class BoardMutator:
    PROBABILITY = 0.2
    ALPHABET = "0123456789,;- +x"

    def insert_character(self, board: str) -> str:
        position = random.randint(0, len(board))
        return board[:position] + random.choice(self.ALPHABET) + board[position:]

    def delete_character(self, board: str) -> str:
        if not board:
            return board
        position = random.randrange(len(board))
        return board[:position] + board[position + 1:]

    def replace_character(self, board: str) -> str:
        if not board:
            return board
        position = random.randrange(len(board))
        return board[:position] + random.choice(self.ALPHABET) + board[position + 1:]

    def mutate_board(self, board: str) -> str:
        if random.random() < self.PROBABILITY:
            operations = [self.insert_character, self.delete_character, self.replace_character]
            mutation = random.choice(operations)
            return mutation(board)
        return board


def is_valid_board(board: str, size: int) -> bool:
    """Cada celda debe ser cero o una potencia de dos mayor que uno."""
    rows = board.split(";")
    if len(rows) != size:
        return False
    for row in rows:
        cells = row.split(",")
        if len(cells) != size:
            return False
        for cell in cells:
            if not cell.isdigit():
                return False
            value = int(cell)
            if value != 0 and (value == 1 or value & (value - 1) != 0):
                return False
    return True
