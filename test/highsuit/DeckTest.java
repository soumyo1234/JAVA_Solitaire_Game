package highsuit;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

class DeckTest {

    @Test
    void testDeckInitialization() {
        Deck deck = new Deck();
        assertEquals(52, deck.size()); // Ensure the deck starts with 52 cards
    }

    @Test
    void testShuffleDeck() {
        Deck deck = new Deck();
        List<Card> originalDeck = deck.getDeck();
        deck.shuffle();
        List<Card> shuffledDeck = deck.getDeck();
        assertNotEquals(originalDeck, shuffledDeck); // After shuffling, deck should change
    }

    @Test
    void testDealCard() {
        Deck deck = new Deck();
        Card dealtCard = deck.dealCard();
        assertNotNull(dealtCard);
        assertEquals(51, deck.size()); // After dealing one card, there should be 51 cards left
    }

    @Test
    void testDealMultipleCards() {
        Deck deck = new Deck();
        List<Card> dealtCards = deck.dealCards(5);
        assertEquals(5, dealtCards.size()); // Ensure 5 cards are dealt
        assertEquals(47, deck.size()); // After dealing 5 cards, there should be 47 cards left
    }
}
