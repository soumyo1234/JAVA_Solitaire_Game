package highsuit;

import java.util.List;

public class Player {
    private String name;
    private List<Card> hand;
    private String bonusSuit;
    private int score;

    public Player(String name, List<Card> hand) {
        this.name = name;
        this.hand = hand;
        this.score = 0;
    }

    public String getName() {
        return name;
    }

    public List<Card> getHand() {
        return hand;
    }

    public String getBonusSuit() {
        return bonusSuit;
    }

    public void selectBonusSuit(String bonusSuit) {
        this.bonusSuit = bonusSuit;
    }

    // Calculate the hand's score based on the bonus suit
    public int calculateHandScore() {
        // Calculate score for each suit
        int[] suitScores = new int[4]; // ♠, ♣, ♦, ♥
        String[] suits = {"♠", "♣", "♦", "♥"};

        for (Card card : hand) {
            for (int i = 0; i < suits.length; i++) {
                if (card.getSuit().equals(suits[i])) {
                    suitScores[i] += card.getValue();
                }
            }
        }

        // Find the highest scoring suit
        int maxScore = 0;
        String highestSuit = "";
        for (int i = 0; i < suits.length; i++) {
            if (suitScores[i] > maxScore) {
                maxScore = suitScores[i];
                highestSuit = suits[i];
            }
        }

        // Add 5 bonus points if the highest suit matches the bonus suit
        if (highestSuit.equals(bonusSuit)) {
            maxScore += 5;
        }

        return maxScore;
    }

    public void updateHand(List<Card> newHand) {
        this.hand = newHand;
    }

    // Add score to the player
    public void addScore(int score) {
        this.score += score;
    }

    public int getScore() {
        return score;
    }
}
