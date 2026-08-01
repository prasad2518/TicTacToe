package tictactoe;

/**
 * Tracks score stats across multiple rounds within a session.
 */
public class ScoreTracker {
    private int playerXWins;
    private int playerOWins;
    private int draws;
    private int totalGames;

    public ScoreTracker() {
        this.playerXWins = 0;
        this.playerOWins = 0;
        this.draws = 0;
        this.totalGames = 0;
    }

    public void recordWin(Mark mark) {
        totalGames++;
        if (mark == Mark.X) {
            playerXWins++;
        } else if (mark == Mark.O) {
            playerOWins++;
        }
    }

    public void recordDraw() {
        totalGames++;
        draws++;
    }

    public void displayScoreboard(String playerXName, String playerOName) {
        System.out.println("\n=================================");
        System.out.println("       SESSION SCOREBOARD        ");
        System.out.println("=================================");
        System.out.printf(" Total Games Played : %d%n", totalGames);
        System.out.printf(" %-18s (X) : %d wins%n", playerXName, playerXWins);
        System.out.printf(" %-18s (O) : %d wins%n", playerOName, playerOWins);
        System.out.printf(" Ties / Draws          : %d%n", draws);
        System.out.println("=================================\n");
    }
}
