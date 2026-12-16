package X0;

import java.util.ArrayList;
import java.util.List;

public abstract class Game {
    private PlayerType[][] gameBoard = new PlayerType[5][5];
    private PlayerType turn = PlayerType.X;
    private PlayerType winner = null;
    private boolean gameOver = false;
    public abstract Player[] createPlayers();


    public synchronized PlayerType getWinner() {
        return winner;
    }

    public synchronized boolean getIsGameOver() {
        return gameOver;
    }

    public synchronized void setGameOver(boolean gameOver) {
        this.gameOver = gameOver;
    }


    public synchronized PlayerType getTurn() {
        return turn;
    }

    public synchronized boolean makeMove(PlayerType type, Cell cell) {
        int row = cell.getRow();
        int col = cell.getCol();

        if (gameOver || turn != type) {
            return false;
        }
        if (row < 0 || row > 4 || col < 0 || col > 4 ) {
            return false;
        }
        if (gameBoard[row][col] != null) {
            return false;
        }
        gameBoard[row][col]=type;
        printBoard();

        if (isWinningMove(type, row, col)) {
            winner = type;
            gameOver = true;
        } else if (type == PlayerType.X) {
            turn = PlayerType.O;
        } else {
            turn = PlayerType.X;
        }

        return true;

    }

    public synchronized void printBoard() {
        for (int row = 0; row < gameBoard.length; row++) {
            for (int col = 0; col < gameBoard[row].length; col++) {
               if(gameBoard[row][col]==null){
                   System.out.print(". ");
               }else{
                   System.out.print(gameBoard[row][col]+" ");
               }
            }
            System.out.println();
        }
    }

    public synchronized List<Cell> getFreeCells() {
        List<Cell> freeCells = new ArrayList<>();
        for (int row = 0; row < gameBoard.length; row++) {
            for (int col = 0; col < gameBoard[row].length; col++) {
                if (gameBoard[row][col] == null) {
                    freeCells.add(new Cell(row, col));
                }
            }
        }
        return freeCells;
    }

    private int countInDirection(PlayerType type, int row, int col, int dRow, int dCol) {
        int count = 0;
        row = row + dRow;
        col = col + dCol;
        while (row >= 0 && row <= 4 && col >= 0 && col <= 4 && gameBoard[row][col] == type) {
            count++;
            row = row + dRow;
            col = col + dCol;
        }
        return count;
    }

    private boolean isWinningMove(PlayerType type, int row, int col) {
        int rowCount = 1 + countInDirection(type, row, col, 0, 1)
                + countInDirection(type, row, col, 0, -1);

        int colCount = 1 + countInDirection(type, row, col, 1, 0)
                + countInDirection(type, row, col, -1, 0);

        int diagonal1 = 1 + countInDirection(type, row, col, 1, 1)
                + countInDirection(type, row, col, -1, -1);

        int diagonal2 = 1 + countInDirection(type, row, col, 1, -1)
                + countInDirection(type, row, col, -1, 1);


        return rowCount >= 4 || colCount >= 4 || diagonal1 >=4 || diagonal2 >=4 ;
    }
}
