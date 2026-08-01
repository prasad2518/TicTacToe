package tictactoe;

import java.util.List;
import java.util.Scanner;

/**
 * Unbeatable AI player implemented using the Minimax algorithm with Alpha-Beta Pruning.
 */
public class AIPlayer extends Player {

    public AIPlayer(String name, Mark mark) {
        super(name, mark);
    }

    @Override
    public Move getMove(Board board, Scanner scanner) {
        System.out.println("🤖 " + name + " (" + mark + ") is thinking...");
        try {
            // Small artificial pause for natural feel during play
            Thread.sleep(400);
        } catch (InterruptedException ignored) {}

        Move bestMove = findBestMove(board);
        System.out.println("🤖 " + name + " places " + mark + " at " + bestMove + ".");
        return bestMove;
    }

    /**
     * Finds the optimal move using Minimax with Alpha-Beta Pruning.
     */
    private Move findBestMove(Board board) {
        int bestVal = Integer.MIN_VALUE;
        Move bestMove = null;
        Mark opponentMark = mark.opposite();

        List<Move> availableMoves = board.getAvailableMoves();

        for (Move move : availableMoves) {
            board.makeMove(move.getRow(), move.getCol(), mark);

            int moveVal = minimax(board, 0, false, Integer.MIN_VALUE, Integer.MAX_VALUE, opponentMark);

            board.undoMove(move.getRow(), move.getCol());

            if (moveVal > bestVal) {
                bestVal = moveVal;
                bestMove = move;
            }
        }

        return bestMove;
    }

    /**
     * Minimax recursive evaluation with Alpha-Beta Pruning.
     *
     * @param board The current state of the board
     * @param depth Current depth in the game tree
     * @param isMaximizing True if evaluating for AI, false for human opponent
     * @param alpha Current alpha value (best value maximizer can guarantee)
     * @param beta Current beta value (best value minimizer can guarantee)
     * @param opponentMark Mark of the opposing player
     * @return Evaluated score for the state
     */
    private int minimax(Board board, int depth, boolean isMaximizing, int alpha, int beta, Mark opponentMark) {
        if (board.hasWon(mark)) {
            return 10 - depth; // Win sooner is better
        }
        if (board.hasWon(opponentMark)) {
            return depth - 10; // Loss later is better
        }
        if (board.isFull()) {
            return 0; // Draw
        }

        if (isMaximizing) {
            int maxEval = Integer.MIN_VALUE;
            for (Move move : board.getAvailableMoves()) {
                board.makeMove(move.getRow(), move.getCol(), mark);
                int eval = minimax(board, depth + 1, false, alpha, beta, opponentMark);
                board.undoMove(move.getRow(), move.getCol());

                maxEval = Math.max(maxEval, eval);
                alpha = Math.max(alpha, eval);
                if (beta <= alpha) {
                    break; // Beta cutoff
                }
            }
            return maxEval;
        } else {
            int minEval = Integer.MAX_VALUE;
            for (Move move : board.getAvailableMoves()) {
                board.makeMove(move.getRow(), move.getCol(), opponentMark);
                int eval = minimax(board, depth + 1, true, alpha, beta, opponentMark);
                board.undoMove(move.getRow(), move.getCol());

                minEval = Math.min(minEval, eval);
                beta = Math.min(beta, eval);
                if (beta <= alpha) {
                    break; // Alpha cutoff
                }
            }
            return minEval;
        }
    }
}
