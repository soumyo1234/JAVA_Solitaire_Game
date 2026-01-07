package highsuit;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CardTest {

    @Test
    void testCardInitialization() {
        Card card = new Card("♠", "A", 11);
        assertEquals("♠", card.getSuit());
        assertEquals("A", card.getRank());
        assertEquals(11, card.getValue());
    }
}
