package highsuit;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HighScoreTable {
    private static final int MAX_SCORES = 5;
    private List<HighScore> scores;

    public HighScoreTable() {
        this.scores = new ArrayList<>();
    }

    // Inner class to represent a single high score entry
    private static class HighScore implements Comparable<HighScore> {
        String playerName;
        int totalScore;
        int rounds;
        double averageScore;

        HighScore(String playerName, int totalScore, int rounds) {
            this.playerName = playerName;
            this.totalScore = totalScore;
            this.rounds = rounds;
            this.averageScore = (double) totalScore / rounds;
        }

        @Override
        public int compareTo(HighScore other) {
            // Sort by average score descending
            return Double.compare(other.averageScore, this.averageScore);
        }

        @Override
        public String toString() {
            return String.format("%s: %.2f (Total: %d over %d rounds)", 
                playerName, averageScore, totalScore, rounds);
        }
    }

    // Add a player's score to the high score table
    public void addScore(String playerName, int totalScore, int rounds) {
        scores.add(new HighScore(playerName, totalScore, rounds));
        // Sort and keep only top 5
        Collections.sort(scores);
        if (scores.size() > MAX_SCORES) {
            scores = scores.subList(0, MAX_SCORES);
        }
    }

    // Display the high score table
    public void displayHighScores() {
        if (scores.isEmpty()) {
            System.out.println("No scores recorded yet.");
            return;
        }

        System.out.println("\n========== HIGH SCORE TABLE (Top 5) ==========");
        int rank = 1;
        for (HighScore score : scores) {
            System.out.println(rank + ". " + score);
            rank++;
        }
        System.out.println("=============================================\n");
    }
}
