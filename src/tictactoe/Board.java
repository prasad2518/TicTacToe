package tictactoe;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents the 3x3 Tic-Tac-Toe game board and handles move logic, state validation, and display.
 */
public class Board {
    public static final int SIZE = 3;
    private final Mark[][] grid;

    public Board() {
        grid = new Mark[SIZE][SIZE];
        reset();
    }

    /**
     * Resets the board to an empty state.
     */
    public void reset() {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                grid[r][c] = Mark.EMPTY;
            }
        }
    }

    /**
     * Checks if a move at 0-indexed (row, col) is valid.
     */
    public boolean isValidMove(int row, int col) {
        return row >= 0 && row < SIZE && col >= 0 && col < SIZE && grid[row][col] == Mark.EMPTY;
    }

    /**
     * Places a mark at specified 0-indexed (row, col).
     */
    public boolean makeMove(int row, int col, Mark mark) {
        if (!isValidMove(row, col)) {
            return false;
        }
        grid[row][col] = mark;
        return true;
    }

    /**
     * Clears specified 0-indexed (row, col) back to Mark.EMPTY (used by Minimax).
     */
    public void undoMove(int row, int col) {
        if (row >= 0 && row < SIZE && col >= 0 && col < SIZE) {
            grid[row][col] = Mark.EMPTY;
        }
    }

    public Mark getCell(int row, int col) {
        return grid[row][col];
    }

    /**
     * Returns true if all cells are filled.
     */
    public boolean isFull() {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                if (grid[r][c] == Mark.EMPTY) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Checks if a specific mark has won the game.
     */
    public boolean hasWon(Mark mark) {
        if (mark == Mark.EMPTY) return false;

        // Check rows and columns
        for (int i = 0; i < SIZE; i++) {
            if (grid[i][0] == mark && grid[i][1] == mark && grid[i][2] == mark) return true;
            if (grid[0][i] == mark && grid[1][i] == mark && grid[2][i] == mark) return true;
        }

        // Check diagonals
        if (grid[0][0] == mark && grid[1][1] == mark && grid[2][2] == mark) return true;
        if (grid[0][2] == mark && grid[1][1] == mark && grid[2][0] == mark) return true;

        return false;
    }

    /**
     * Gets the winning Mark if one exists, otherwise returns Mark.EMPTY.
     */
    public Mark getWinner() {
        if (hasWon(Mark.X)) return Mark.X;
        if (hasWon(Mark.O)) return Mark.O;
        return Mark.EMPTY;
    }

    /**
     * Returns true if the game is over (win or draw).
     */
    public boolean isGameOver() {
        return getWinner() != Mark.EMPTY || isFull();
    }

    /**
     * Returns a list of all available valid moves.
     */
    public List<Move> getAvailableMoves() {
        List<Move> moves = new ArrayList<>();
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                if (grid[r][c] == Mark.EMPTY) {
                    moves.add(new Move(r, c));
                }
            }
        }
        return moves;
    }

    /**
     * Displays the current board state with clear row and column numbers.
     */
    public void displayBoard() {
        System.out.println();
        System.out.println("       Col 1   Col 2   Col 3");
        System.out.println("     +-------+-------+-------+");
        for (int r = 0; r < SIZE; r++) {
            System.out.print("Row " + (r + 1) + "|");
            for (int c = 0; c < SIZE; c++) {
                char symbol = grid[r][c].getSymbol();
                if (symbol == ' ') {
                    // Display subtle dot for empty cells to enhance visibility
                    System.out.print("   .   |");
                } else {
                    System.out.print("   " + symbol + "   |");
                }
            }
            System.out.println();
            System.out.println("     +-------+-------+-------+");
        }
        System.out.println();
    }
}
