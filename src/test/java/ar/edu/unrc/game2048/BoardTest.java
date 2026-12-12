package ar.edu.unrc.game2048;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.Test;

import ar.edu.unrc.game2048.Board.Position;

public class BoardTest {
    @Test
    public void scoreCanExceedIntegerMaxValue() {
        Board board = new Board(2, "536870912,536870912;536870912,536870912");
        board.moveLeft();
        assertEquals(2147483648L, board.getScore());
    }

    /*Necesary method, wich is used to make manual boards */
    private Board createEmptyBoard(){
        Board board = new Board();
        int size = board.getSize();

        for(int i = 0; i < size; i++){
            for(int j = 0; j < size; j++){
                Cell cell = new Cell(0);
                board.setCell(i, j, cell);
            }
        }

        return board;
    }

    /*Private void for creating a 4x4 board with two "2" looking like this:*/
    // _ _ _ _
    // _ 2 _ _
    // _ _ 2 _
    // _ _ _ _
    private Board createBoardTest1(){
        Board board = createEmptyBoard();
        Cell cell1 = new Cell(2);
        Cell cell2 = new Cell(2);

        board.setCell(1, 1, cell1);
        board.setCell(2, 2, cell2);

        return board;
    }

    /*Private void for creating a 4x4 board with "2" and "4" looking like this:*/
    // 2 4 2 4
    // 4 2 4 2
    // 2 4 2 4
    // 4 2 4 2
    private Board createFullLosingBoard(){
        Board board = createEmptyBoard();
        Cell cell1 = new Cell(2);
        Cell cell2 = new Cell(4);

        //Filling the board with a pattern that makes it impossible to merge any cells
        for(int i = 0; i < 4; i++){
            for(int j = 0; j < 4; j++){
                if((i+j) % 2 == 0){
                    board.setCell(i, j, cell1);
                }else{
                    board.setCell(i, j, cell2);
                }
            }
        }

        return board;
    }


    /*First constructor test*/
    @Test
    public void boardBasicConstructor(){
        //ARRANGE
        Board board = new Board();
        int tilesInicialesEsperadas = 2;
        int sizeEsperado = 4;
        int boardSize = board.getSize();

        //ACT
        Set listaVacias = board.getEmptyPositions();
        int cantidadCeldasVacias = listaVacias.size();
        int cantidadCeldas = sizeEsperado * sizeEsperado;
        
        //ASSERT
        assertTrue(boardSize == sizeEsperado);
        assertTrue(cantidadCeldasVacias == cantidadCeldas-tilesInicialesEsperadas);
    }

    /*Second constructor test*/
    @Test
    public void boardInt(){
        //ARRANGE
        int sizeEsperado = 4;
        int tilesInicialesEsperadas = 2;
        Board board = new Board(sizeEsperado); 
        int size = board.getSize();

        //ACT
        Set listaVacias = board.getEmptyPositions();
        int cantidadCeldasVacias = listaVacias.size();
        int cantidadCeldas = sizeEsperado * sizeEsperado;

        //ASSERT
        //Checks if the board is 4x4
        assert(size == sizeEsperado);
        //Checks if there's two random tiles
        assertTrue(cantidadCeldasVacias == cantidadCeldas-tilesInicialesEsperadas);
    } 

    /*Second constructor test*/
    @Test
    public void copyConstructor(){
        //ARRANGE
        Board board1 = new Board();
        Board board2;

        //ACT
        board2 = new Board(board1);

        //ASSERT
        assertTrue(board1.equals(board2));
    }

    @Test
    public void getSize(){
        //ARRANGE
        int expectedSize = 4;
        Board board = new Board();
 
        //ACTT
        int gettedSize = board.getSize();
        
        //ASSERT
        assertTrue(gettedSize == expectedSize);
    }

    @Test
    public void getScore(){
        //ARRANGE
        int expectedScore = 0;  
        Board board = new Board();
 
        //ACTT
        long gettedScore = board.getScore();
        
        //ASSERT
        assertTrue(gettedScore == expectedScore);
    }

    @Test
    public void repOKForNewBoard(){
        Board board = new Board();

        assertTrue(board.repOK());
    }

    @Test
    public void getScore2(){
        //ARRANGE
        Board board = createBoardTest1(); 
        int expectedScore = 4;

        //ACT
        board.moveRight();
        board.moveUp();
        
        //ASSERT
        long actualScore = board.getScore();
        assertTrue(actualScore == expectedScore);
    }

    @Test
    public void getCellInBoard(){
        //Arrange
        Board board = createBoardTest1();
        Cell expectedCell = new Cell(2);
 
        //Act
        Cell gettedCell = board.getCell(1, 1);
        
        //Assert
        assertTrue(gettedCell.equals(expectedCell));
    }

    @Test
    public void getCellOutOfBoard(){
        //Arrange
        Board board = createBoardTest1();
        
        //Assert
        assertThrows(IndexOutOfBoundsException.class, () -> {
            board.getCell(5, 5);
        });
    }

    @Test
    public void setCellInBoard(){
        //Arrange
        Board board = createBoardTest1();
        Cell expectedCell = new Cell(4);
 
        //Act
        board.setCell(1, 1, expectedCell);
        Cell gettedCell = board.getCell(1, 1);
        
        //Assert
        assertTrue(gettedCell.equals(expectedCell));
    }

    @Test
    public void setCellOutOfBoard(){
        //Arrange
        Board board = createBoardTest1();
        Cell expectedCell = new Cell(4);
        
        //Assert
        assertThrows(IndexOutOfBoundsException.class, () -> {
            board.setCell(5, 5, expectedCell);
        });
    }

    @Test
    public void setCellNull(){
        //Arrange
        Board board = createBoardTest1();
        
        //Assert
        assertThrows(IllegalArgumentException.class, () -> {
            board.setCell(1, 1, null);
        });
    }

    @Test
    public void getEmptyPositions(){
        //Arrange
        Board board = createBoardTest1();
        Set<Position> expectedEmptyPositions = new HashSet<>();
        //Primera fila
        expectedEmptyPositions.add(new Position(0, 0));
        expectedEmptyPositions.add(new Position(0, 1));
        expectedEmptyPositions.add(new Position(0, 2));
        expectedEmptyPositions.add(new Position(0, 3));
        //Segunda fila
        expectedEmptyPositions.add(new Position(1, 0));
        expectedEmptyPositions.add(new Position(1, 2));
        expectedEmptyPositions.add(new Position(1, 3));
        //Tercera fila
        expectedEmptyPositions.add(new Position(2, 0));
        expectedEmptyPositions.add(new Position(2, 1));
        expectedEmptyPositions.add(new Position(2, 3));
        //Cuarta fila
        expectedEmptyPositions.add(new Position(3, 0));
        expectedEmptyPositions.add(new Position(3, 1));
        expectedEmptyPositions.add(new Position(3, 2));
        expectedEmptyPositions.add(new Position(3, 3));

        //Act
        Set<Position> gettedEmptyPositions = board.getEmptyPositions();
        
        //Assert
        assertTrue(gettedEmptyPositions.equals(expectedEmptyPositions));
    }

    @Test
    public void hasEmptyCells(){
        //Arrange
        Board board = createBoardTest1();
 
        //Act
        boolean hasEmptyCells = board.hasEmptyCells();
        
        //Assert
        assertTrue(hasEmptyCells);
    }

    @Test
    public void hasNoEmptyCells(){
        //Arrange
        Board board = new Board();
        int size = board.getSize();

        for(int i = 0; i < size; i++){
            for(int j = 0; j < size; j++){
                Cell cell = new Cell(2);
                board.setCell(i, j, cell);
            }
        }

        //Act
        boolean hasEmptyCells = board.hasEmptyCells();
        
        //Assert
        assertFalse(hasEmptyCells);
    }

    @Test
    public void isWinningBoard(){
        //Arrange
        Board board = createEmptyBoard();
        Cell cell1 = new Cell(2048);
        board.setCell(1, 1, cell1);

        //Act
        boolean isWinningBoard = board.isWinningBoard();
        
        //Assert
        assertTrue(isWinningBoard);
    }

    @Test
    public void isNotWinningBoard(){
        //Arrange
        Board board = createEmptyBoard();
        Cell cell1 = new Cell(2);
        board.setCell(1, 1, cell1);

        //Act
        boolean isWinningBoard = board.isWinningBoard();
        
        //Assert
        assertFalse(isWinningBoard);
    }

    @Test
    public void emptyIsNotLosingBoard(){
        //Arrange
        Board board = createEmptyBoard();
        //Act
        boolean isLosingBoard = board.isLosingBoard();
        //Assert
        assertFalse(isLosingBoard);
    }

    @Test
    public void upMergeIsNotLosingBoard(){
        //Arrange
        Board board = createFullLosingBoard();
        Cell cell1 = new Cell(2);
        Cell cell2 = new Cell(8);
        //Set this board to look like this (there is only an up merge possible):
        // 2 4 2 4
        // 2 8 4 2
        // 8 4 2 4
        // 4 2 4 2
        board.setCell(1, 0, cell1);
        board.setCell(2, 0, cell2);
        board.setCell(1, 1, cell2);

        //Act
        boolean isLosingBoard = board.isLosingBoard();

        //Assert
        assertFalse(isLosingBoard);
    }

    @Test
    public void rightMergeIsNotLosingBoard(){
        //Arrange
        Board board = createFullLosingBoard();
        Cell cell1 = new Cell(2);
        Cell cell2 = new Cell(8);
        //Set this board to look like this (there is only an right merge possible):
        // 2 4 2 2
        // 4 2 4 8
        // 2 4 2 4
        // 4 2 4 2
        board.setCell(0, 3, cell1);
        board.setCell(1, 3, cell2);

        //Act
        boolean isLosingBoard = board.isLosingBoard();

        //Assert
        assertFalse(isLosingBoard);
    }

    @Test
    public void downMergeIsNotLosingBoard(){
        //Arrange
        Board board = createFullLosingBoard();
        Cell cell1 = new Cell(2);
        Cell cell2 = new Cell(8);
        //Set this board to look like this (there is only an down merge possible):
        // 2 4 2 4
        // 4 2 4 2
        // 2 4 2 4
        // 2 8 4 2
        board.setCell(3, 0, cell1);
        board.setCell(3, 1, cell2);

        //Act
        boolean isLosingBoard = board.isLosingBoard();

        //Assert
        assertFalse(isLosingBoard);
    }

    @Test
    public void leftMergeIsNotLosingBoard(){
        //Arrange
        Board board = createFullLosingBoard();
        Cell cell1 = new Cell(2);
        Cell cell2 = new Cell(8);
        //Set this board to look like this (there is only an left merge possible):
        // 2 4 2 4
        // 4 2 4 2
        // 8 4 2 4
        // 2 2 4 2
        board.setCell(3, 0, cell1);
        board.setCell(2, 0, cell2);

        //Act
        boolean isLosingBoard = board.isLosingBoard();

        //Assert
        assertFalse(isLosingBoard);
    }

    // ==================== MOVE OPERATIONS (WITH DESIGN PROBLEMS) ====================
    //Problems to solve:
    //1°: Sometimes when you moveDown(), some numbers wich are alone desapear
    @Test
    public void noMergeMoveRight(){
        //Arrange
        //Set this board to look like this:
        // 2 0 0 0
        // 0 0 0 0
        // 4 0 0 0
        // 4 0 0 0
        Board board = createEmptyBoard();
        Cell cell1 = new Cell(2);
        Cell cell2 = new Cell(4);
        Cell cell3 = new Cell(4);

        board.setCell(0,0,cell1);
        board.setCell(2,0,cell2);
        board.setCell(3,0,cell3);
        
        System.out.println("BOARD INICIAL");
        System.out.println(board.toString());

        //Act
        boolean bool = board.moveRight();
        System.out.println("BOARD RESULTANTE");
        System.out.println(board.toString());

        //Assert
        //The expected board looks like this:
        // 0 0 0 2
        // 0 0 0 0
        // 0 0 0 4
        // 0 0 0 4
        Cell topCell = board.getCell(0, 3);
        Cell middleCell = board.getCell(2, 3);
        Cell bottomCell = board.getCell(3, 3);

        assertTrue(topCell.getValue() == 2);
        assertTrue(middleCell.getValue() == 4);
        assertTrue(bottomCell.getValue() == 4);
        assertTrue(board.getScore() == 0);
        assertTrue(bool);
    }

    @Test 
    public void mergeMoveRight(){
        //Arrange
        //Set this board to look like this:
        // 2 0 2 4
        // 0 0 0 0
        // 0 0 0 0
        // 0 0 0 0
        Board board = createEmptyBoard();
        Cell cell1 = new Cell(2);
        Cell cell2 = new Cell(2);
        Cell cell3 = new Cell(4);

        board.setCell(0,0,cell1);
        board.setCell(0,2,cell2);
        board.setCell(0,3,cell3);
        
        System.out.println("BOARD INICIAL");
        System.out.println(board.toString());

        //Act
        boolean bool = board.moveRight();
        System.out.println("BOARD RESULTANTE");
        System.out.println(board.toString());

        //Assert
        //The expected board looks like this
        // 0 0 4 4
        // 0 0 0 0
        // 0 0 0 0
        // 0 0 0 0

        Cell middleCell = board.getCell(0, 2);
        Cell rightCell = board.getCell(0, 3);
        
        assertTrue(middleCell.getValue() == 4);
        assertTrue(rightCell.getValue() == 4);
        assertTrue(board.getScore() == 4);
        assertTrue(bool);
    }

    @Test
    public void noMergeMoveLeft(){
        //Arrange
        //Set this board to look like this:
        // 0 0 0 2
        // 0 0 0 0
        // 0 0 0 4
        // 0 0 0 4
        Board board = createEmptyBoard();
        Cell cell1 = new Cell(2);
        Cell cell2 = new Cell(4);
        Cell cell3 = new Cell(4);

        board.setCell(0,3,cell1);
        board.setCell(2,3,cell2);
        board.setCell(3,3,cell3);
        
        System.out.println("BOARD INICIAL");
        System.out.println(board.toString());

        //Act
        boolean bool = board.moveLeft();
        System.out.println("BOARD RESULTANTE");
        System.out.println(board.toString());

        //Assert
        //The expected board looks like this:
        // 2 0 0 0
        // 0 0 0 0
        // 4 0 0 0
        // 4 0 0 0
        Cell topCell = board.getCell(0, 0);
        Cell middleCell = board.getCell(2, 0);
        Cell bottomCell = board.getCell(3, 0);

        assertTrue(topCell.getValue() == 2);
        assertTrue(middleCell.getValue() == 4);
        assertTrue(bottomCell.getValue() == 4);
        assertTrue(board.getScore() == 0);
        assertTrue(bool);
    }

        @Test 
    public void mergeMoveLeft(){
        //Arrange
        //Set this board to look like this:
        // 2 0 2 4
        // 0 0 0 0
        // 0 0 0 0
        // 0 0 0 0
        Board board = createEmptyBoard();
        Cell cell1 = new Cell(2);
        Cell cell2 = new Cell(2);
        Cell cell3 = new Cell(4);

        board.setCell(0,0,cell1);
        board.setCell(0,2,cell2);
        board.setCell(0,3,cell3);
        
        System.out.println("BOARD INICIAL");
        System.out.println(board.toString());

        //Act
        boolean bool = board.moveLeft();
        System.out.println("BOARD RESULTANTE");
        System.out.println(board.toString());

        //Assert
        //The expected board looks like this
        // 4 4 0 0
        // 0 0 0 0
        // 0 0 0 0
        // 0 0 0 0

        Cell leftCell = board.getCell(0, 0);
        Cell middleCell = board.getCell(0, 1);
        
        assertTrue(leftCell.getValue() == 4);
        assertTrue(middleCell.getValue() == 4);
        assertTrue(board.getScore() == 4);
        assertTrue(bool);
    }

    @Test
    public void noMergeMoveUp(){
        //Arrange
        //Set this board to look like this:
        // 0 0 0 0
        // 0 0 0 0
        // 0 0 0 0
        // 2 4 0 4

        Board board = createEmptyBoard();
        Cell cell1 = new Cell(2);
        Cell cell2 = new Cell(4);
        Cell cell3 = new Cell(4);
        
        board.setCell(3, 0, cell1);
        board.setCell(3,1,cell2);
        board.setCell(3, 3, cell3);

        System.out.println("BOARD INICIAL");
        System.out.println(board.toString());

        //Act
        boolean bool = board.moveUp();
        System.out.println("BOARD RESULTANTE");
        System.out.println(board.toString());

        //Assert
        //The expected board looks like this
        // 2 4 0 4
        // 0 0 0 0
        // 0 0 0 0
        // 0 0 0 0

        Cell leftCell = board.getCell(0, 0);
        Cell middleCell = board.getCell(0, 1);
        Cell rightCell = board.getCell(0, 3);

        assertTrue(leftCell.getValue() == 2);
        assertTrue(middleCell.getValue() == 4);
        assertTrue(rightCell.getValue() == 4);
        assertTrue(board.getScore() == 0);
        assertTrue(bool);
    }

    @Test 
    public void mergeMoveUp(){
        //Arrange
        //Set this board to look like this:
        // 4 0 0 0
        // 0 0 0 0
        // 2 0 0 0
        // 2 0 0 0
        Board board = createEmptyBoard();
        Cell cell1 = new Cell(4);
        Cell cell2 = new Cell(2);
        Cell cell3 = new Cell(2);
        board.setCell(0,0,cell1);
        board.setCell(2,0,cell2);
        board.setCell(3,0,cell3);
        
        System.out.println("BOARD INICIAL");
        System.out.println(board.toString());

        //Act
        board.moveUp();
        System.out.println("BOARD RESULTANTE");
        System.out.println(board.toString());

        
        //Assert
        //The expected board looks like this
        // 4 0 0 0
        // 4 0 0 0
        // 0 0 0 0
        // 0 0 0 0
        Cell topCell = board.getCell(0, 0);
        Cell middleCell = board.getCell(1, 0);

        assertTrue(topCell.getValue() == 4);
        assertTrue(middleCell.getValue() == 4);
    }


    @Test
    public void noMergeMoveDown(){
        //Arrange
        //Set this board to look like this:
        // 2 4 0 4
        // 0 0 0 0
        // 0 0 0 0
        // 0 0 0 0
        Board board = createEmptyBoard();
        Cell cell1 = new Cell(2);
        Cell cell2 = new Cell(4);
        Cell cell3 = new Cell(4);
        
        board.setCell(0, 0, cell1);
        board.setCell(0,1,cell2);
        board.setCell(0, 3, cell3);

        System.out.println("BOARD INICIAL");
        System.out.println(board.toString());

        //Act
        boolean bool = board.moveDown();
        System.out.println("BOARD RESULTANTE");
        System.out.println(board.toString());

        //Assert
        //The expected board looks like this
        // 0 0 0 0
        // 0 0 0 0
        // 0 0 0 0
        // 2 4 0 4
        Cell leftCell = board.getCell(3, 0);
        Cell middleCell = board.getCell(3, 1);
        Cell rightCell = board.getCell(3, 3);

        assertTrue(leftCell.getValue() == 2);
        assertTrue(middleCell.getValue() == 4);
        assertTrue(rightCell.getValue() == 4);
        assertTrue(board.getScore() == 0);
        assertTrue(bool);
    }

    @Test
    public void mergeMoveDown(){
        //Arrange
        //Set this board to look like this:
        // 2 0 0 0
        // 0 0 0 0
        // 2 0 0 0
        // 4 0 0 0
        Board board = createEmptyBoard();
        Cell cell1 = new Cell(2);
        Cell cell2 = new Cell(2);
        Cell cell3 = new Cell(4);
        board.setCell(0,0,cell1);
        board.setCell(2,0,cell2);
        board.setCell(3,0,cell3);
        
        System.out.println("BOARD INICIAL");
        System.out.println(board.toString());

        //Act
        board.moveDown();
        System.out.println("BOARD RESULTANTE");
        System.out.println(board.toString());

        
        //Assert
        //The expected board looks like this
        // 0 0 0 0
        // 0 0 0 0
        // 4 0 0 0
        // 4 0 0 0
        Cell middleCell = board.getCell(2, 0);
        Cell bottomCell = board.getCell(3, 0);

        assertTrue(middleCell.getValue() == 4);
        assertTrue(bottomCell.getValue() == 4);
        assertTrue(board.getScore() == 4);
    }

    // ==================== EQUALS (BRANCHES) ====================

    @Test
    public void equalsSameInstance(){
        //Arrange
        Board board = createBoardTest1();

        //Act & Assert
        assertTrue(board.equals(board));
    }

    @Test
    public void equalsNull(){
        //Arrange
        Board board = createBoardTest1();

        //Act & Assert
        assertFalse(board.equals(null));
    }

    @Test
    public void equalsDifferentClass(){
        //Arrange
        Board board = createBoardTest1();

        //Act & Assert
        assertFalse(board.equals("not a board"));
    }

    @Test
    public void equalsDifferentSize(){
        //Arrange
        Board board4 = new Board(4);
        Board board2 = new Board(2);

        //Act & Assert
        assertFalse(board4.equals(board2));
    }

    @Test
    public void equalsDifferentGrid(){
        //Arrange
        //Two empty boards, then one gets an extra tile
        Board board1 = createEmptyBoard();
        Board board2 = createEmptyBoard();
        board2.setCell(0, 0, new Cell(2));

        //Act & Assert
        assertFalse(board1.equals(board2));
    }

    @Test
    public void equalsDifferentScore(){
        //Arrange
        Board board1 = createBoardTest1();
        Board board2 = new Board(board1);
        //Only board1 merges, so its score changes
        board1.moveRight();
        board1.moveUp();

        //Act & Assert
        assertFalse(board1.equals(board2));
    }

    // ==================== MOVE RETURNS FALSE (BRANCH) ====================

    @Test
    public void moveOnEmptyBoardReturnsFalse(){
        //Arrange
        Board board = createEmptyBoard();

        //Act
        boolean moved = board.moveUp();

        //Assert
        assertFalse(moved);
    }

    @Test
    public void moveWithNoChangeReturnsFalse(){
        //Arrange
        //Full checkerboard: no slide and no merge possible when moving left
        Board board = createFullLosingBoard();

        //Act
        boolean moved = board.moveLeft();

        //Assert
        assertFalse(moved);
    }

    // ==================== isLosingBoard TRUE (BRANCH) ====================

    @Test
    public void fullBoardWithNoMergesIsLosingBoard(){
        //Arrange
        // 2 4 2 4
        // 4 2 4 2
        // 2 4 2 4
        // 4 2 4 2
        Board board = createFullLosingBoard();

        //Act
        boolean isLosingBoard = board.isLosingBoard();

        //Assert
        assertTrue(isLosingBoard);
    }

    // ==================== isFull (BRANCHES) ====================

    @Test
    public void isFullWhenBoardIsFull(){
        //Arrange
        Board board = createEmptyBoard();
        int size = board.getSize();
        for(int i = 0; i < size; i++){
            for(int j = 0; j < size; j++){
                board.setCell(i, j, new Cell(2));
            }
        }

        //Act
        boolean isFull = board.isFull();

        //Assert
        assertTrue(isFull);
    }

    @Test
    public void isNotFullWhenBoardHasEmptyCells(){
        //Arrange
        Board board = createBoardTest1();

        //Act
        boolean isFull = board.isFull();

        //Assert
        assertFalse(isFull);
    }
    @Test
    public void createInvalidBoard1(){
        assertThrows(IllegalArgumentException.class, () -> {
            new Board(-1);
        });
    }

    @Test
    public void createInvalidBoard2(){
        assertThrows(IllegalArgumentException.class, () -> {
            new Board(0);
        });
    }

    @Test 
    public void invalidValidatePosition1(){
        Board board = new Board(5);
        Cell cell = new Cell(2);

        assertThrows(IndexOutOfBoundsException.class, ()->{
            board.setCell(7, 2, cell);
        });

        assertThrows(IndexOutOfBoundsException.class, ()->{
            board.setCell(2, 7, cell);
        });

        assertThrows(IndexOutOfBoundsException.class, ()->{
            board.setCell(7, 7, cell);
        });

        assertThrows(IndexOutOfBoundsException.class, ()->{
            board.setCell(2, -7, cell);
        });
        
        assertThrows(IndexOutOfBoundsException.class, ()->{
            board.setCell(-7, 2, cell);
        });

        assertThrows(IndexOutOfBoundsException.class, ()->{
            board.setCell(-7, -7, cell);
        });
    }

    /*Testea los limites justos del validatePosition para matar los mutantes de boundary.
      Como pasarse del borde igual tira ArrayIndexOutOfBoundsException (que tambien es
      IndexOutOfBoundsException), chequeamos el mensaje para asegurarnos de que la excepcion
      salga del propio validatePosition y no del acceso al array.*/
    @Test
    public void validatePositionEnLosBordes(){
        //ARRANGE
        Board board = new Board(5);
        Cell cell = new Cell(2);

        //ACT + ASSERT
        //Justo en size (5) tiene que tirar desde validatePosition, tanto por fila como por columna
        IndexOutOfBoundsException filaAlta = assertThrows(IndexOutOfBoundsException.class, ()->{
            board.setCell(5, 2, cell);
        });
        assertTrue(filaAlta.getMessage().contains("is out of bounds for board size"));

        IndexOutOfBoundsException columnaAlta = assertThrows(IndexOutOfBoundsException.class, ()->{
            board.getCell(2, 5);
        });
        assertTrue(columnaAlta.getMessage().contains("is out of bounds for board size"));

        //Justo en -1 tambien tiene que tirar desde validatePosition
        IndexOutOfBoundsException filaBaja = assertThrows(IndexOutOfBoundsException.class, ()->{
            board.getCell(-1, 2);
        });
        assertTrue(filaBaja.getMessage().contains("is out of bounds for board size"));

        IndexOutOfBoundsException columnaBaja = assertThrows(IndexOutOfBoundsException.class, ()->{
            board.setCell(2, -1, cell);
        });
        assertTrue(columnaBaja.getMessage().contains("is out of bounds for board size"));

        //Los bordes validos (0 y size-1) NO tienen que tirar nada
        assertDoesNotThrow(()->{
            board.setCell(0, 0, cell);
        });
        assertDoesNotThrow(()->{
            board.setCell(4, 4, cell);
        });
        assertDoesNotThrow(()->{
            board.getCell(0, 4);
        });
        assertDoesNotThrow(()->{
            board.getCell(4, 0);
        });
    }

    @Test
    public void toStringDeTableroVacioMuestraBordesYCeldasVacias(){
        Board board = createEmptyBoard();
        int size = board.getSize();

        String borde = "+" + "-----+".repeat(size) + "\n";
        String filaVacia = "|" + "     |".repeat(size) + "\n";

        StringBuilder esperado = new StringBuilder("Score: 0\n");
        for(int r = 0; r < size; r++){
            esperado.append(borde).append(filaVacia);
        }
        esperado.append(borde);

        assertEquals(esperado.toString(), board.toString());
    }

    @Test
    public void toStringMuestraLosValoresDeLasCeldasFormateados(){
        //Tablero de createBoardTest1: celdas (1,1) y (2,2) con valor 2, el resto vacio
        Board board = createBoardTest1();
        int size = board.getSize();

        String borde = "+" + "-----+".repeat(size) + "\n";

        StringBuilder esperado = new StringBuilder("Score: 0\n");
        for(int r = 0; r < size; r++){
            esperado.append(borde).append("|");
            for(int c = 0; c < size; c++){
                boolean tieneValor = (r == 1 && c == 1) || (r == 2 && c == 2);
                esperado.append(tieneValor ? String.format("%5d", 2) : "     ").append("|");
            }
            esperado.append("\n");
        }
        esperado.append(borde);

        assertEquals(esperado.toString(), board.toString());
    }
}

