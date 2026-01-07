package highsuit;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Deck {
    private List<Card> deck;

    public Deck() {
        this.deck = new ArrayList<>();
        initializeDeck();
    }

    // Initialize the deck with 52 cards
    private void initializeDeck() {
        String[] suits = {"♠", "♣", "♦", "♥"};
        String[] ranks = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K", "A"};
        int[] values = {2, 3, 4, 5, 6, 7, 8, 9, 10, 10, 10, 10, 11}; // Ace is 11, face cards are 10

        for (String suit : suits) {
            for (int i = 0; i < ranks.length; i++) {
                deck.add(new Card(suit, ranks[i], values[i]));
            }
        }
    }

    // Shuffle the deck
    public void shuffle() {
        Collections.shuffle(deck);
    }

    // Deal a single card from the deck
    public Card dealCard() {
        if (!deck.isEmpty()) {
            return deck.remove(deck.size() - 1); // Deal from the end of the deck
        }
        return null; // Return null if the deck is empty
    }

    // Deal multiple cards at once
    public List<Card> dealCards(int numCards) {
        List<Card> dealtCards = new ArrayList<>();
        for (int i = 0; i < numCards; i++) {
            Card card = dealCard();
            if (card != null) {
                dealtCards.add(card);
            }
        }
        return dealtCards;
    }

    // Reset the deck (used for a new game)
    public void resetDeck() {
        deck.clear();
        initializeDeck();
    }

    // Get the size of the deck
    public int size() {
        return deck.size();
    }

    // Get a copy of the deck (for testing purposes)
    public List<Card> getDeck() {
        return new ArrayList<>(deck);
    }
}
