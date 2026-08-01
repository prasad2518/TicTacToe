package tictactoe;

import java.util.Scanner;

/**
 * Abstract base class for players in Tic-Tac-Toe.
 */
public abstract class Player {
    protected final String name;
    protected final Mark mark;

    public Player(String name, Mark mark) {
        this.name = name;
        this.mark = mark;
    }

    public String getName() {
        return name;
    }

    public Mark getMark() {
        return mark;
    }

    /**
     * Obtains a valid move from the player for the given board state.
     */
    public abstract Move getMove(Board board, Scanner scanner);
}
