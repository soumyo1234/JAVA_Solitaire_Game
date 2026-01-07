package highsuit;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Scanner;

class GameLogicTest {

    @Test
    void testHumanPlayerScore() {
        Player player = new Player("Player 1", List.of(
            new Card("♠", "2", 2),
            new Card("♠", "3", 3),
            new Card("♦", "4", 4),
            new Card("♠", "5", 5),
            new Card("♣", "6", 6)
        ));

        player.selectBonusSuit("♠");
        GameLogic gameLogic = new GameLogic(List.of(player), 1, new Scanner(""));
        gameLogic.calculateRoundScores();
        
        assertEquals(15, player.getScore()); // 2 + 3 + 5 = 10, +5 bonus = 15
    }

    @Test
    void testComputerPlayerBonusSuitSelection() {
        // Create a computer player with a hand
        Player computerPlayer = new Player("Computer", List.of(
            new Card("♠", "2", 2),
            new Card("♠", "3", 3),
            new Card("♦", "4", 4),
            new Card("♠", "5", 5),
            new Card("♣", "6", 6)
        ));

        GameLogic gameLogic = new GameLogic(List.of(computerPlayer), 1, new Scanner(""));
        gameLogic.computerTurn(computerPlayer);

        // Check if computer player selected the correct bonus suit (♠ is the best suit)
        assertEquals("♠", computerPlayer.getBonusSuit());
    }

    @Test
    void testCardReplacement() {
        // Set up the game state with a player and some cards
        Player player = new Player("Player 1", List.of(
            new Card("♠", "2", 2),
            new Card("♠", "3", 3),
            new Card("♦", "4", 4),
            new Card("♠", "5", 5),
            new Card("♣", "6", 6)
        ));

        GameLogic gameLogic = new GameLogic(List.of(player), 1, new Scanner(""));

        // Simulate replacing the first card (index 0)
        player.updateHand(List.of(
            new Card("♠", "10", 10),
            new Card("♠", "3", 3),
            new Card("♦", "4", 4),
            new Card("♠", "5", 5),
            new Card("♣", "6", 6)
        ));

        // Ensure the first card was replaced correctly
        assertEquals("10♠", player.getHand().get(0).toString());
    }
}
