package highsuit;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GameLogic {
    private List<Player> players;
    private Deck deck;
    private int rounds;
    private List<String> replayLogs; // Store game state for replay
    private Scanner scanner; // Shared scanner instance

    public GameLogic(List<Player> players, int rounds, Scanner scanner) {
        this.players = players;
        this.rounds = rounds;
        this.deck = new Deck();
        this.replayLogs = new ArrayList<>();
        this.scanner = scanner;
    }

    // Start the game
    public void startGame() {
        // Game loop for the rounds
        for (int round = 1; round <= rounds; round++) {
            // Reset deck and shuffle at the start of each round
            deck.resetDeck();
            deck.shuffle();

            System.out.println("\n========== ROUND " + round + " ==========");

            for (Player player : players) {
                // Deal 5 cards to each player at the start of the round
                List<Card> hand = deck.dealCards(5);
                player.updateHand(hand);

                System.out.println(player.getName() + "'s hand: " + player.getHand());


                if (player.getName().equals("Computer")) {
                    computerTurn(player);
                } else {
                    // If human player, let them select bonus suit
                    String bonusSuit = getBonusSuit(scanner, player);
                    player.selectBonusSuit(bonusSuit);
                    
                    // Replace cards for human player
                    replaceCards(scanner, player);
                }

                // Store round details for replay
                replayLogs.add("\n--- " + player.getName() + " (Round " + round + ") ---");
                replayLogs.add("Hand: " + player.getHand());
                replayLogs.add("Bonus Suit Selected: " + player.getBonusSuit());
            }

            calculateRoundScores();
        }

        displayScores();
        showReplay();
    }

    public void computerTurn(Player computerPlayer) {
        String bestSuit = selectBestBonusSuit(computerPlayer);
        computerPlayer.selectBonusSuit(bestSuit);

        replaceCards(computerPlayer);
    }

    private String selectBestBonusSuit(Player computerPlayer) {
        int[] suitScores = new int[4]; // ♠, ♣, ♦, ♥
        String[] suits = {"♠", "♣", "♦", "♥"};

        for (Card card : computerPlayer.getHand()) {
            for (int i = 0; i < suits.length; i++) {
                if (card.getSuit().equals(suits[i])) {
                    suitScores[i] += card.getValue();
                }
            }
        }

        int maxScore = -1;
        String bestSuit = "";
        for (int i = 0; i < suits.length; i++) {
            if (suitScores[i] > maxScore) {
                maxScore = suitScores[i];
                bestSuit = suits[i];
            }
        }

        return bestSuit; // Return the best suit based on the highest score
    }

    // Card replacement logic for both player and computer
    private void replaceCards(Scanner scanner, Player player) {
        try {
            // Display the player's current hand and ask for cards to replace
            System.out.println(player.getName() + ", your hand is: " + player.getHand());
            System.out.println("Enter card positions to replace (e.g., 1,2,3 for positions of cards, or press Enter to skip):");

            // Read input from the player (for human player)
            String input = "";
            if (scanner.hasNextLine()) {
                input = scanner.nextLine().trim();
            } else {
                System.out.println("No input available. Skipping card replacement.");
                return;
            }
            
            if (input.isEmpty()) {
                // No cards to replace
                System.out.println("No cards replaced.");
                return;
            }

            String[] positions = input.split(",");

            // Convert positions to indices (adjusting for zero-based index)
            List<Integer> positionsToReplace = new ArrayList<>();
            for (String position : positions) {
                try {
                    int pos = Integer.parseInt(position.trim()) - 1;
                    if (pos >= 0 && pos < player.getHand().size()) {
                        positionsToReplace.add(pos);
                    } else {
                        System.out.println("Invalid position: " + (pos + 1) + ". Please enter a position between 1 and " + player.getHand().size());
                    }
                }
                catch (NumberFormatException e) {
                    System.out.println("Invalid position: " + position);
                }
            }
            
            if (positionsToReplace.isEmpty()) {
                System.out.println("No valid cards to replace.");
                return;
            }

            List<Card> newHand = new ArrayList<>(player.getHand());
            for (int pos : positionsToReplace) {
                Card newCard = deck.dealCard(); 
                if (newCard != null) {
                    newHand.set(pos, newCard); 
                }
            }

            player.updateHand(newHand);
            System.out.println(player.getName() + "'s new hand: " + player.getHand());
            
            replayLogs.add("Cards replaced at positions: " + input);
        } catch (Exception e) {
            System.out.println("Error during card replacement: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void replaceCards(Player computerPlayer) {
        List<Card> hand = computerPlayer.getHand();
        String bonusSuit = computerPlayer.getBonusSuit();
        
        int[] suitScores = new int[4]; // ♠, ♣, ♦, ♥
        String[] suits = {"♠", "♣", "♦", "♥"};
        
        for (Card card : hand) {
            for (int i = 0; i < suits.length; i++) {
                if (card.getSuit().equals(suits[i])) {
                    suitScores[i] += card.getValue();
                }
            }
        }
        
        int minScore = Integer.MAX_VALUE;
        String weakestSuit = "";
        for (int i = 0; i < suits.length; i++) {
            if (suitScores[i] < minScore) {
                minScore = suitScores[i];
                weakestSuit = suits[i];
            }
        }
        
        List<Card> newHand = new ArrayList<>(hand);
        int cardsReplaced = 0;
        for (int i = 0; i < hand.size() && cardsReplaced < 4; i++) {
            if (hand.get(i).getSuit().equals(weakestSuit)) {
                Card newCard = deck.dealCard();
                if (newCard != null) {
                    newHand.set(i, newCard);
                    cardsReplaced++;
                }
            }
        }
        
        computerPlayer.updateHand(newHand);
        System.out.println("Computer replaced " + cardsReplaced + " cards from " + weakestSuit + " suit.");
        System.out.println("Computer's new hand: " + computerPlayer.getHand());
        
        replayLogs.add("Computer replaced " + cardsReplaced + " cards from " + weakestSuit + " suit.");
    }

    public void calculateRoundScores() {
        for (Player player : players) {
            int score = player.calculateHandScore();
            player.addScore(score);
            System.out.println(player.getName() + " scored: " + score);
        }
    }

    private void displayScores() {
        System.out.println("Final Scores:");
        for (Player player : players) {
            System.out.println(player.getName() + " total score: " + player.getScore());
        }
    }

    private void showReplay() {
        System.out.println("Game Replay:");
        for (String log : replayLogs) {
            System.out.println(log); 
        }
    }

    private String getBonusSuit(Scanner scanner, Player player) {
        String bonusSuit = "";
        while (true) {
            System.out.println(player.getName() + ", choose your bonus suit: ♠, ♣, ♦, ♥");
            
            if (!scanner.hasNextLine()) {
                System.out.println("No input available. Using default bonus suit: ♠");
                bonusSuit = "♠";
                break;
            }
            
            bonusSuit = scanner.nextLine().trim();

            if (bonusSuit.equals("♠") || bonusSuit.equals("♣") || bonusSuit.equals("♦") || bonusSuit.equals("♥")) {
                break;  
            } else {
                System.out.println("Invalid input. Please choose one of the following suits: ♠, ♣, ♦, ♥");
            }
        }
        return bonusSuit;
    }
}
