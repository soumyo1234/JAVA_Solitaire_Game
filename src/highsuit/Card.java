package highsuit;

public class Card {
    private String suit;
    private String rank;
    private int value;

    // Constructor to create a card with suit, rank, and value
    public Card(String suit, String rank, int value) {
        this.suit = suit;
        this.rank = rank;
        this.value = value;
    }

    // Getters for suit, rank, and value
    public String getSuit() {
        return suit;
    }

    public String getRank() {
        return rank;
    }

    public int getValue() {
        return value;
    }

    @Override
    public String toString() {
        return rank + suit; // Representation like 2♠, A♥, etc.
    }
}
