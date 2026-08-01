package tictactoe;

/**
 * Represents a move on the Tic-Tac-Toe board (row and col are 0-indexed internally).
 */
public class Move {
    private final int row;
    private final int col;

    public Move(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    @Override
    public String toString() {
        // Display as 1-indexed for user readability
        return "(" + (row + 1) + ", " + (col + 1) + ")";
    }
}
