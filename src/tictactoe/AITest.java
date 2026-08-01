package tictactoe;

import java.util.Scanner;

/**
 * Verification test suite for Tic-Tac-Toe AI and Board mechanics.
 */
public class AITest {
    public static void main(String[] args) {
        System.out.println("🧪 Running Automated Verification Tests...");
        int passed = 0;
        int failed = 0;

        // Test 1: AI immediate win
        if (testAIImmediateWin()) {
            System.out.println("  ✅ PASS: AI takes immediate win");
            passed++;
        } else {
            System.out.println("  ❌ FAIL: AI failed to take immediate win");
            failed++;
        }

        // Test 2: AI immediate block
        if (testAIImmediateBlock()) {
            System.out.println("  ✅ PASS: AI blocks opponent winning move");
            passed++;
        } else {
            System.out.println("  ❌ FAIL: AI failed to block opponent winning move");
            failed++;
        }

        // Test 3: AI vs AI always draws
        if (testAIvsAIGuaranteedDraw()) {
            System.out.println("  ✅ PASS: AI vs AI always results in a Draw (Unbeatable)");
            passed++;
        } else {
            System.out.println("  ❌ FAIL: AI vs AI resulted in a win/loss");
            failed++;
        }

        // Test 4: Board win detection
        if (testBoardWinDetection()) {
            System.out.println("  ✅ PASS: Board win/draw condition detection");
            passed++;
        } else {
            System.out.println("  ❌ FAIL: Board win/draw condition detection");
            failed++;
        }

        System.out.println("\nTest Summary: " + passed + " Passed, " + failed + " Failed.");
        if (failed > 0) {
            System.exit(1);
        }
    }

    private static boolean testAIImmediateWin() {
        Board board = new Board();
        // X X .
        // O O .
        // . . .
        // AI is X, moves available: (0,2) wins immediately
        board.makeMove(0, 0, Mark.X);
        board.makeMove(1, 0, Mark.O);
        board.makeMove(0, 1, Mark.X);
        board.makeMove(1, 1, Mark.O);

        AIPlayer ai = new AIPlayer("TestAI", Mark.X);
        Move move = ai.getMove(board, new Scanner(""));
        return move.getRow() == 0 && move.getCol() == 2;
    }

    private static boolean testAIImmediateBlock() {
        Board board = new Board();
        // O O .
        // X . .
        // . . .
        // AI is X, Opponent O threatens (0,2). AI must block at (0,2).
        board.makeMove(0, 0, Mark.O);
        board.makeMove(1, 0, Mark.X);
        board.makeMove(0, 1, Mark.O);

        AIPlayer ai = new AIPlayer("TestAI", Mark.X);
        Move move = ai.getMove(board, new Scanner(""));
        return move.getRow() == 0 && move.getCol() == 2;
    }

    private static boolean testAIvsAIGuaranteedDraw() {
        Board board = new Board();
        AIPlayer aiX = new AIPlayer("AI_X", Mark.X);
        AIPlayer aiO = new AIPlayer("AI_O", Mark.O);
        Player current = aiX;
        Scanner dummyScanner = new Scanner("");

        while (!board.isGameOver()) {
            Move move = current.getMove(board, dummyScanner);
            board.makeMove(move.getRow(), move.getCol(), current.getMark());
            current = (current == aiX) ? aiO : aiX;
        }

        return board.getWinner() == Mark.EMPTY && board.isFull();
    }

    private static boolean testBoardWinDetection() {
        Board b1 = new Board();
        b1.makeMove(0, 0, Mark.X);
        b1.makeMove(1, 1, Mark.X);
        b1.makeMove(2, 2, Mark.X);
        if (b1.getWinner() != Mark.X) return false;

        Board b2 = new Board();
        b2.makeMove(0, 2, Mark.O);
        b2.makeMove(1, 1, Mark.O);
        b2.makeMove(2, 0, Mark.O);
        if (b2.getWinner() != Mark.O) return false;

        return true;
    }
}
