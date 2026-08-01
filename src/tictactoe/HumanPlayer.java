package tictactoe;

import java.util.Scanner;

/**
 * Represents a human player controlled via console input with comprehensive input validation.
 */
public class HumanPlayer extends Player {

    public HumanPlayer(String name, Mark mark) {
        super(name, mark);
    }

    @Override
    public Move getMove(Board board, Scanner scanner) {
        while (true) {
            System.out.print(name + " (" + mark + "), enter your move (Row 1-3 and Col 1-3, e.g., '1 2' or '1,2'): ");
            String line = scanner.nextLine().trim();

            if (line.isEmpty()) {
                System.out.println("❌ Input cannot be empty. Please enter row and column numbers.");
                continue;
            }

            // Replace commas and extra spaces to support formats like "1,2", "1 2", or "1 , 2"
            String[] tokens = line.replaceAll(",", " ").trim().split("\\s+");

            if (tokens.length < 2) {
                System.out.println("❌ Invalid input format! Please enter TWO numbers: row and column (e.g., '1 3').");
                continue;
            }

            int userRow;
            int userCol;

            try {
                userRow = Integer.parseInt(tokens[0]);
                userCol = Integer.parseInt(tokens[1]);
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input! Row and column must be whole numbers (1, 2, or 3).");
                continue;
            }

            // Convert 1-indexed input to 0-indexed internal format
            int r = userRow - 1;
            int c = userCol - 1;

            if (userRow < 1 || userRow > Board.SIZE || userCol < 1 || userCol > Board.SIZE) {
                System.out.println("❌ Out of range! Row and Column must both be between 1 and 3.");
                continue;
            }

            if (!board.isValidMove(r, c)) {
                System.out.println("❌ Cell (" + userRow + ", " + userCol + ") is already occupied! Choose an empty cell.");
                continue;
            }

            return new Move(r, c);
        }
    }
}
