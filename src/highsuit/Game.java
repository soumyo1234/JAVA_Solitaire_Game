package highsuit;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Game {
    private static HighScoreTable highScoreTable = new HighScoreTable();

    public static void main(String[] args) {
        // Using try-with-resources to automatically close the scanner
        try (Scanner scanner = new Scanner(System.in)) {

            boolean playAgain = true;
            while (playAgain) {
                // Ask for the number of players
                int playerCount = getNumberOfPlayers(scanner);

                // Collect player names with appropriate validation for non-empty input
                List<Player> players = new ArrayList<>();
                for (int i = 1; i <= playerCount; i++) {
                    String playerName = getPlayerName(scanner, i);
                    players.add(new Player(playerName, new ArrayList<>()));
                }

                // Ask for the number of rounds with input validation
                int rounds = getNumberOfRounds(scanner);

                // Start the game with the specified number of rounds
                GameLogic gameLogic = new GameLogic(players, rounds, scanner);
                gameLogic.startGame();

                // Add each player's score to high score table
                for (Player player : players) {
                    highScoreTable.addScore(player.getName(), player.getScore(), rounds);
                }

                // Display high score table
                highScoreTable.displayHighScores();

                // Ask if they want to play again
                System.out.println("Do you want to play again? (yes/no):");
                if (scanner.hasNextLine()) {
                    String response = scanner.nextLine().trim().toLowerCase();
                    playAgain = response.equals("yes") || response.equals("y");
                } else {
                    playAgain = false; // Exit game if no input available
                }
            }

            System.out.println("Thanks for playing HighSuit!");
        }
    }

    // Method to ask for the number of players
    private static int getNumberOfPlayers(Scanner scanner) {
        int playerCount = 0;
        while (playerCount < 1) {
            System.out.println("Enter the number of players (1 or 2):");
            if (scanner.hasNextInt()) {
                playerCount = scanner.nextInt();
                if (playerCount < 1 || playerCount > 2) {
                    System.out.println("Invalid number of players. Please enter 1 or 2.");
                    playerCount = 0;  // Reset playerCount to ensure valid input
                }
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();  // Clear the invalid input
            }
        }
        scanner.nextLine(); // Consume the newline after the number
        return playerCount;
    }

    // Method to collect each player's name
    private static String getPlayerName(Scanner scanner, int playerIndex) {
        String playerName = "";
        while (playerName.trim().isEmpty()) {
            System.out.println("Enter Player " + playerIndex + " name:");
            playerName = scanner.nextLine();
            if (playerName.trim().isEmpty()) {
                System.out.println("Player " + playerIndex + " name cannot be empty. Please try again.");
            }
        }
        return playerName;
    }

    // Method to ask for the number of rounds with input validation
    private static int getNumberOfRounds(Scanner scanner) {
        int rounds = 0;
        while (rounds < 1 || rounds > 3) {
            System.out.println("Enter number of rounds (1 to 3):");
            if (scanner.hasNextInt()) {
                rounds = scanner.nextInt();
                if (rounds < 1 || rounds > 3) {
                    System.out.println("Invalid number of rounds. Please enter a number between 1 and 3.");
                }
            } else {
                System.out.println("Invalid input. Please enter a number between 1 and 3.");
                scanner.next(); // Clear the invalid input
            }
        }
        scanner.nextLine(); // Consume the newline after the number
        return rounds;
    }
}
