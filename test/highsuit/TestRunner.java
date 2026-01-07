package highsuit;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Simple test runner for HighSuit game tests
 * This runner executes tests manually without requiring JUnit framework
 */
public class TestRunner {
    private static int testsRun = 0;
    private static int testsPassed = 0;
    private static int testsFailed = 0;
    private static List<String> failureMessages = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("========== HighSuit Game Test Suite ==========\n");

        // Run Card Tests
        System.out.println("Running CardTest...");
        testCardInitialization();

        // Run Deck Tests
        System.out.println("\nRunning DeckTest...");
        testDeckInitialization();
        testShuffleDeck();
        testDealCard();
        testDealMultipleCards();

        // Run Player Tests
        System.out.println("\nRunning PlayerTest...");
        testScoreCalculation();
        testUpdateHand();

        // Run GameLogic Tests
        System.out.println("\nRunning GameLogicTest...");
        testHumanPlayerScore();
        testComputerPlayerBonusSuitSelection();
        testCardReplacement();

        // Print summary
        printTestSummary();
    }

    // ============= Card Tests =============
    private static void testCardInitialization() {
        try {
            Card card = new Card("♠", "A", 11);
            assertTrue("Card suit should be ♠", card.getSuit().equals("♠"));
            assertTrue("Card rank should be A", card.getRank().equals("A"));
            assertTrue("Card value should be 11", card.getValue() == 11);
            testPassed("testCardInitialization");
        } catch (Exception e) {
            testFailed("testCardInitialization", e);
        }
    }

    // ============= Deck Tests =============
    private static void testDeckInitialization() {
        try {
            Deck deck = new Deck();
            assertTrue("Deck should have 52 cards", deck.size() == 52);
            testPassed("testDeckInitialization");
        } catch (Exception e) {
            testFailed("testDeckInitialization", e);
        }
    }

    private static void testShuffleDeck() {
        try {
            Deck deck = new Deck();
            List<Card> originalDeck = new ArrayList<>(deck.getDeck());
            deck.shuffle();
            List<Card> shuffledDeck = deck.getDeck();
            // Note: shuffle might theoretically result in the same order, but probability is extremely low
            assertTrue("Deck should be shuffled", !originalDeck.equals(shuffledDeck) || originalDeck.size() == 0);
            testPassed("testShuffleDeck");
        } catch (Exception e) {
            testFailed("testShuffleDeck", e);
        }
    }

    private static void testDealCard() {
        try {
            Deck deck = new Deck();
            Card dealtCard = deck.dealCard();
            assertTrue("Dealt card should not be null", dealtCard != null);
            assertTrue("Deck should have 51 cards after dealing one", deck.size() == 51);
            testPassed("testDealCard");
        } catch (Exception e) {
            testFailed("testDealCard", e);
        }
    }

    private static void testDealMultipleCards() {
        try {
            Deck deck = new Deck();
            List<Card> dealtCards = deck.dealCards(5);
            assertTrue("Should deal 5 cards", dealtCards.size() == 5);
            assertTrue("Deck should have 47 cards after dealing 5", deck.size() == 47);
            testPassed("testDealMultipleCards");
        } catch (Exception e) {
            testFailed("testDealMultipleCards", e);
        }
    }

    // ============= Player Tests =============
    private static void testScoreCalculation() {
        try {
            Player player = new Player("Player 1", List.of(
                new Card("♠", "2", 2),
                new Card("♠", "3", 3),
                new Card("♦", "4", 4),
                new Card("♠", "5", 5),
                new Card("♣", "6", 6)
            ));

            player.selectBonusSuit("♠");
            int score = player.calculateHandScore();
            // ♠: 2+3+5 = 10, ♦: 4, ♣: 6
            // Highest suit is ♠ with 10 points, bonus suit is ♠, so score = 10 + 5 = 15
            assertTrue("Score should be 15 (10 + 5 bonus)", score == 15);
            testPassed("testScoreCalculation");
        } catch (Exception e) {
            testFailed("testScoreCalculation", e);
        }
    }

    private static void testUpdateHand() {
        try {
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
            assertTrue("Hand should be updated", player.getHand().equals(newHand));
            testPassed("testUpdateHand");
        } catch (Exception e) {
            testFailed("testUpdateHand", e);
        }
    }

    // ============= GameLogic Tests =============
    private static void testHumanPlayerScore() {
        try {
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

            assertTrue("Player score should be 15 (10 + 5 bonus)", player.getScore() == 15);
            testPassed("testHumanPlayerScore");
        } catch (Exception e) {
            testFailed("testHumanPlayerScore", e);
        }
    }

    private static void testComputerPlayerBonusSuitSelection() {
        try {
            Player computerPlayer = new Player("Computer", List.of(
                new Card("♠", "2", 2),
                new Card("♠", "3", 3),
                new Card("♦", "4", 4),
                new Card("♠", "5", 5),
                new Card("♣", "6", 6)
            ));

            GameLogic gameLogic = new GameLogic(List.of(computerPlayer), 1, new Scanner(""));
            gameLogic.computerTurn(computerPlayer);

            assertTrue("Computer should select ♠ as bonus suit", computerPlayer.getBonusSuit().equals("♠"));
            testPassed("testComputerPlayerBonusSuitSelection");
        } catch (Exception e) {
            testFailed("testComputerPlayerBonusSuitSelection", e);
        }
    }

    private static void testCardReplacement() {
        try {
            Player player = new Player("Player 1", List.of(
                new Card("♠", "2", 2),
                new Card("♠", "3", 3),
                new Card("♦", "4", 4),
                new Card("♠", "5", 5),
                new Card("♣", "6", 6)
            ));

            GameLogic gameLogic = new GameLogic(List.of(player), 1, new Scanner(""));

            player.updateHand(List.of(
                new Card("♠", "10", 10),
                new Card("♠", "3", 3),
                new Card("♦", "4", 4),
                new Card("♠", "5", 5),
                new Card("♣", "6", 6)
            ));

            assertTrue("First card should be 10♠", player.getHand().get(0).toString().equals("10♠"));
            testPassed("testCardReplacement");
        } catch (Exception e) {
            testFailed("testCardReplacement", e);
        }
    }

    // ============= Test Utilities =============
    private static void assertTrue(String message, boolean condition) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    private static void testPassed(String testName) {
        testsRun++;
        testsPassed++;
        System.out.println("  ✓ " + testName);
    }

    private static void testFailed(String testName, Exception e) {
        testsRun++;
        testsFailed++;
        String message = testName + " - " + (e.getMessage() != null ? e.getMessage() : e.getClass().getSimpleName());
        failureMessages.add(message);
        System.out.println("  ✗ " + testName);
        System.out.println("    Error: " + e.getMessage());
    }

    private static void printTestSummary() {
        System.out.println("\n========== Test Summary ==========");
        System.out.println("Tests Run:    " + testsRun);
        System.out.println("Tests Passed: " + testsPassed);
        System.out.println("Tests Failed: " + testsFailed);

        if (testsFailed > 0) {
            System.out.println("\nFailed Tests:");
            for (String failure : failureMessages) {
                System.out.println("  - " + failure);
            }
        }

        System.out.println("==================================");
        if (testsFailed == 0) {
            System.out.println("✓ All tests passed!");
        } else {
            System.out.println("✗ Some tests failed.");
        }
    }
}
