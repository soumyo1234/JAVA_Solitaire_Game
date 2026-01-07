package highsuit;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

class PlayerTest {

    @Test
    void testScoreCalculation() {
        // Create a player and a hand with specific cards
        Player player = new Player("Player 1", List.of(
            new Card("♠", "2", 2),
            new Card("♠", "3", 3),
            new Card("♦", "4", 4),
            new Card("♠", "5", 5),
            new Card("♣", "6", 6)
        ));

        // Set bonus suit to ♠
        player.selectBonusSuit("♠");
        
        // Calculate the hand score based on the bonus suit (♠)
        int score = player.calculateHandScore();
        assertEquals(15, score); // ♠: 2+3+5=10, highest suit is ♠ with bonus = 10+5 = 15
    }

    @Test
    void testUpdateHand() {
        Player player = new Player("Player 1", List.of(
            new Card("♠", "2", 2),
            new Card("♠", "3", 3),
            new Card("♦", "4", 4),
            new Card("♠", "5", 5),
            new Card("♣", "6", 6)
        ));

        List<Card> newHand = List.of(
            new Card("♥", "7", 7),
            new Card("♦", "8", 8),
            new Card("♠", "9", 9),
            new Card("♣", "10", 10),
            new Card("♦", "J", 10)
        );

        player.updateHand(newHand);
        assertEquals(newHand, player.getHand()); // Ensure hand is updated
    }
}
