package tictactoe;

/**
 * Represents the mark on a Tic-Tac-Toe board cell.
 */
public enum Mark {
    X('X'),
    O('O'),
    EMPTY(' ');

    private final char symbol;

    Mark(char symbol) {
        this.symbol = symbol;
    }

    public char getSymbol() {
        return symbol;
    }

    /**
     * Returns the opposite player mark (X -> O, O -> X).
     */
    public Mark opposite() {
        if (this == X) return O;
        if (this == O) return X;
        return EMPTY;
    }

    @Override
    public String toString() {
        return String.valueOf(symbol);
    }
}
