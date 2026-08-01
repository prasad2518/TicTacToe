package tictactoe;

import java.util.Scanner;

/**
 * Main game orchestrator for managing game loop, mode selection, player turns, and session state.
 */
public class Game {
    private final Board board;
    private final ScoreTracker scoreTracker;
    private final Scanner scanner;

    public Game() {
        this.board = new Board();
        this.scoreTracker = new ScoreTracker();
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        printBanner();

        boolean keepPlaying = true;
        while (keepPlaying) {
            int mode = selectGameMode();
            Player playerX;
            Player playerO;

            if (mode == 1) {
                // Player vs Player
                System.out.print("\nEnter name for Player 1 (X): ");
                String p1Name = scanner.nextLine().trim();
                if (p1Name.isEmpty()) p1Name = "Player 1";

                System.out.print("Enter name for Player 2 (O): ");
                String p2Name = scanner.nextLine().trim();
                if (p2Name.isEmpty()) p2Name = "Player 2";

                playerX = new HumanPlayer(p1Name, Mark.X);
                playerO = new HumanPlayer(p2Name, Mark.O);
            } else {
                // Player vs AI
                int firstChoice = selectFirstPlayer();
                if (firstChoice == 1) {
                    // Human is X (goes first)
                    System.out.print("\nEnter your name: ");
                    String name = scanner.nextLine().trim();
                    if (name.isEmpty()) name = "Human";

                    playerX = new HumanPlayer(name, Mark.X);
                    playerO = new AIPlayer("Unbeatable AI", Mark.O);
                } else {
                    // AI is X (goes first)
                    System.out.print("\nEnter your name: ");
                    String name = scanner.nextLine().trim();
                    if (name.isEmpty()) name = "Human";

                    playerX = new AIPlayer("Unbeatable AI", Mark.X);
                    playerO = new HumanPlayer(name, Mark.O);
                }
            }

            playSingleMatch(playerX, playerO);

            keepPlaying = askPlayAgain();
            if (keepPlaying) {
                board.reset();
            }
        }

        System.out.println("\nThanks for playing Tic-Tac-Toe! Final Stats:");
        scoreTracker.displayScoreboard("Player X", "Player O");
    }

    private void playSingleMatch(Player playerX, Player playerO) {
        Player current = playerX;

        System.out.println("\n---------------------------------");
        System.out.println(" 🎮 MATCH STARTED: " + playerX.getName() + " (X) vs " + playerO.getName() + " (O)");
        System.out.println("---------------------------------");

        board.displayBoard();

        while (!board.isGameOver()) {
            System.out.println("It's " + current.getName() + "'s turn (" + current.getMark() + ").");
            Move move = current.getMove(board, scanner);

            board.makeMove(move.getRow(), move.getCol(), current.getMark());
            board.displayBoard();

            Mark winner = board.getWinner();
            if (winner != Mark.EMPTY) {
                Player winningPlayer = (winner == Mark.X) ? playerX : playerO;
                System.out.println("🎉 CONGRATULATIONS! " + winningPlayer.getName() + " (" + winner + ") WINS THE MATCH! 🎉");
                scoreTracker.recordWin(winner);
                break;
            } else if (board.isFull()) {
                System.out.println("🤝 IT'S A DRAW! Excellent game by both sides.");
                scoreTracker.recordDraw();
                break;
            }

            // Switch player
            current = (current == playerX) ? playerO : playerX;
        }

        scoreTracker.displayScoreboard(playerX.getName(), playerO.getName());
    }

    private int selectGameMode() {
        while (true) {
            System.out.println("\nSelect Game Mode:");
            System.out.println(" 1. Player vs Player (Human vs Human)");
            System.out.println(" 2. Player vs AI (Unbeatable Minimax AI)");
            System.out.print("Enter choice (1 or 2): ");

            String input = scanner.nextLine().trim();
            if (input.equals("1")) return 1;
            if (input.equals("2")) return 2;

            System.out.println("❌ Invalid choice! Please enter '1' or '2'.");
        }
    }

    private int selectFirstPlayer() {
        while (true) {
            System.out.println("\nWho goes first?");
            System.out.println(" 1. You (Human plays X)");
            System.out.println(" 2. AI (AI plays X)");
            System.out.print("Enter choice (1 or 2): ");

            String input = scanner.nextLine().trim();
            if (input.equals("1")) return 1;
            if (input.equals("2")) return 2;

            System.out.println("❌ Invalid choice! Please enter '1' or '2'.");
        }
    }

    private boolean askPlayAgain() {
        while (true) {
            System.out.print("Do you want to play another game? (y/n): ");
            String choice = scanner.nextLine().trim().toLowerCase();
            if (choice.equals("y") || choice.equals("yes")) {
                return true;
            } else if (choice.equals("n") || choice.equals("no")) {
                return false;
            }
            System.out.println("❌ Invalid response. Please enter 'y' for Yes or 'n' for No.");
        }
    }

    private void printBanner() {
        System.out.println("==================================================");
        System.out.println("      ❌⭕ UNBEATABLE TIC-TAC-TOE JAVA ⭕❌      ");
        System.out.println("==================================================");
    }
}
