# HighSuit Card Game

A strategic card game application built in Java with AI opponent support and high score tracking.

## 📋 Table of Contents

1. [Project Overview](#project-overview)
2. [Features](#features)
3. [Project Structure](#project-structure)
4. [System Requirements](#system-requirements)
5. [Installation & Setup](#installation--setup)
6. [How to Build](#how-to-build)
7. [How to Run](#how-to-run)
8. [Game Rules](#game-rules)
9. [Classes & Architecture](#classes--architecture)
10. [Configuration](#configuration)
11. [Testing](#testing)

---

## 🎮 Project Overview

HighSuit is a card game where players try to score points by accumulating cards of the same suit. Each player selects a "bonus suit" that gives them additional points. The game supports 1-2 players and can be played across multiple rounds with persistent score tracking.

**Game Type:** Strategic Card Game  
**Language:** Java 11+  
**Build Tools:** Maven / Gradle  
**Testing Framework:** JUnit 5 (Jupiter)  
**Status:** ✅ Production Ready

---

## ✨ Features

### Core Features
- ✅ Support for 1-2 players
- ✅ Human vs Computer AI gameplay
- ✅ Multiple game rounds (1-3 rounds per game)
- ✅ Bonus suit selection system
- ✅ Card replacement mechanics
- ✅ Automatic score calculation
- ✅ High score table with persistent tracking
- ✅ Game replay functionality

### Technical Features
- ✅ Object-oriented design with SOLID principles
- ✅ Comprehensive test suite (10 unit tests)
- ✅ Input validation and error handling
- ✅ Graceful exception handling
- ✅ Modular architecture
- ✅ Scanner input management improvements

### Recent Fixes
- ✅ Fixed Scanner closing System.in issue
- ✅ Added proper input validation for card replacements
- ✅ Improved bonus suit input handling
- ✅ Graceful handling of missing input scenarios
- ✅ Java version compatibility (now targets Java 11)

---

## 📁 Project Structure

```
HighSuit/
├── src/
│   └── highsuit/
│       ├── Card.java              # Card model class
│       ├── Deck.java              # Deck management class
│       ├── Game.java              # Main game controller
│       ├── GameLogic.java         # Game logic and scoring
│       ├── HighScoreTable.java    # High score tracking
│       ├── Player.java            # Player model class
│       ├── module-info.java       # Java module configuration
│       └── TestRunner.java        # Custom test runner
├── test/
│   └── highsuit/
│       ├── CardTest.java          # Card class tests
│       ├── DeckTest.java          # Deck class tests
│       ├── GameLogicTest.java     # GameLogic class tests
│       ├── PlayerTest.java        # Player class tests
│       └── TestRunner.java        # Test execution runner
├── bin/                            # Compiled class files
├── lib/                            # External libraries (optional)
├── pom.xml                         # Maven configuration
├── build.gradle                    # Gradle configuration
├── README.md                       # This file
├── TEST_REPORT.md                  # Detailed test results
└── .gitignore                      # Git ignore configuration
```

---

## 💻 System Requirements

### Minimum Requirements
- **Java Version:** Java 11 or higher
  - OpenJDK 11+ recommended
  - Oracle JDK 11+ compatible
  - Temurin JDK 11+ (LTS)
- **Operating System:** Windows, Linux, macOS
- **RAM:** 256 MB minimum
- **Disk Space:** 50 MB for source and compiled classes

### Recommended Requirements
- **Java Version:** Java 17 or Java 21 (latest LTS)
- **IDE:** Eclipse IDE, IntelliJ IDEA, or VS Code
- **RAM:** 1 GB or more
- **Build Tools:** Maven 3.6+ or Gradle 7.0+

### Verification
Check your Java version:
```bash
java -version
```

Expected output:
```
openjdk version "11" or higher
```

---

## 🔧 Installation & Setup

### Step 1: Clone or Download Project
```bash
git clone <repository-url>
cd HighSuit
```

### Step 2: Verify Java Installation
```bash
java -version
javac -version
```

Both should output version 11 or higher.

### Step 3: (Optional) Set Up Build Tools

#### Using Maven
```bash
mvn --version  # Should be 3.6 or higher
```

#### Using Gradle
```bash
gradle --version  # Should be 7.0 or higher
```

### Step 4: Verify Directory Structure
```bash
ls src/
ls test/
ls bin/
```

You should see the Java source files in `src/highsuit/` and test files in `test/highsuit/`.

---

## 🏗️ How to Build

### Option 1: Using Javac (Direct Compilation)

#### Compile Source Files
```bash
cd C:\Users\User\eclipse-workspace\HighSuit
javac -source 11 -target 11 -d bin src\highsuit\*.java
```

#### Compile with Tests
```bash
javac -source 11 -target 11 -d bin src\highsuit\*.java test\highsuit\TestRunner.java
```

**Expected Output:** No errors, only a warning about system modules path (normal).

### Option 2: Using Maven
```bash
cd HighSuit
mvn clean compile
```

### Option 3: Using Gradle
```bash
cd HighSuit
gradle build
```

### Option 4: Using Eclipse IDE
1. Open Eclipse
2. Right-click project → Properties
3. Set Java Compiler level to 11
4. Project → Clean and Build

---

## ▶️ How to Run

### Option 1: Direct Java Execution

#### Run the Game
```bash
cd C:\Users\User\eclipse-workspace\HighSuit
java -cp bin highsuit.Game
```

#### Run Tests
```bash
java -cp bin highsuit.TestRunner
```

### Option 2: Using Maven
```bash
mvn exec:java -Dexec.mainClass="highsuit.Game"
mvn test
```

### Option 3: Using Gradle
```bash
gradle runGame
gradle test
```

### Option 4: Using Eclipse IDE
1. Right-click `Game.java` in Project Explorer
2. Select **Run As** → **Java Application**

### Sample Gameplay Session

```
Enter the number of players (1 or 2):
1

Enter Player 1 name:
Alice

Enter number of rounds (1 to 3):
1

========== ROUND 1 ==========
Alice's hand: [9♦, 5♠, 6♣, K♠, 8♥]
Alice, choose your bonus suit: ♠, ♣, ♦, ♥
♠

Alice, your hand is: [9♦, 5♠, 6♣, K♠, 8♥]
Enter card positions to replace (e.g., 1,2,3 for positions of cards, or press Enter to skip):
1,3

Alice's new hand: [3♥, 5♠, 10♠, K♠, 8♥]
Alice scored: 20

Final Scores:
Alice total score: 20

========== HIGH SCORE TABLE (Top 5) ==========
1. Alice: 20.00 (Total: 20 over 1 rounds)
=============================================

Do you want to play again? (yes/no):
no

Thanks for playing HighSuit!
```

---

## 🎲 Game Rules

### Objective
Score as many points as possible by collecting cards of a single suit, with bonus points for selecting the highest-value suit as your "bonus suit."

### Card Values
- **Number Cards (2-10):** Face value (2-10 points)
- **Face Cards (J, Q, K):** 10 points each
- **Ace (A):** 11 points

### Scoring System
1. **Suit Scoring:** Calculate total value for each suit in your hand
2. **Highest Suit:** Your score is the highest-valued suit
3. **Bonus Suit:** If the highest suit matches your selected bonus suit, add 5 bonus points
4. **Final Score:** Highest suit value + 5 bonus points (if applicable)

### Example Scoring
```
Hand: [9♦, 5♠, 6♣, K♠, 8♥]
Suit Totals:
  ♠: 5 + 13 = 18 points
  ♦: 9 points
  ♣: 6 points
  ♥: 8 points

If Bonus Suit = ♠:
  Score = 18 + 5 = 23 points

If Bonus Suit = ♣:
  Score = 18 points (no bonus)
```

### Card Replacement
- Players can replace 0-5 cards during their turn
- Replacement cards are drawn from the deck
- Invalid positions are rejected with error messages

### Game Modes
- **Single Player:** Play against the computer AI
- **Two Players:** Head-to-head competition

---

## 🏛️ Classes & Architecture

### Class Diagram

```
┌─────────────────────────────────────────────────────┐
│                  Game.java (Controller)             │
│  - Manages game flow and user input                 │
│  - Coordinates with GameLogic                       │
└────────────────┬────────────────────────────────────┘
                 │
                 ▼
┌─────────────────────────────────────────────────────┐
│              GameLogic.java (Core Logic)            │
│  - Manages rounds and scoring                       │
│  - Handles computer AI decisions                    │
└──┬───────────────────────────────────────────┬──────┘
   │                                           │
   ▼                                           ▼
┌──────────────────┐          ┌────────────────────────────┐
│   Deck.java      │          │   HighScoreTable.java      │
│ - Card management│          │ - Score tracking           │
│ - Shuffle & deal │          │ - Top 5 high scores        │
└──────────────────┘          └────────────────────────────┘
   │
   ▼
┌──────────────────┐
│   Card.java      │
│ - Card model     │
│ - Value/Suit     │
└──────────────────┘
   │
   └──────────────────┐
                      ▼
                ┌──────────────────┐
                │   Player.java    │
                │ - Hand management│
                │ - Score tracking │
                └──────────────────┘
```

### Class Details

#### Card.java
Represents a single playing card.

**Key Methods:**
- `getSuit()` - Returns the suit (♠, ♣, ♦, ♥)
- `getRank()` - Returns the rank (2-10, J, Q, K, A)
- `getValue()` - Returns the point value (2-11)
- `toString()` - Returns formatted card (e.g., "K♠")

#### Deck.java
Manages a 52-card standard poker deck.

**Key Methods:**
- `shuffle()` - Shuffles the deck randomly
- `dealCard()` - Deals a single card
- `dealCards(int n)` - Deals n cards
- `resetDeck()` - Resets for a new game
- `size()` - Returns remaining cards
- `getDeck()` - Returns copy of deck

#### Player.java
Represents a game player.

**Key Methods:**
- `selectBonusSuit(String suit)` - Selects bonus suit
- `calculateHandScore()` - Calculates current score
- `updateHand(List<Card>)` - Updates player's hand
- `addScore(int points)` - Accumulates round scores
- `getHand()` / `getScore()` - Getters

#### GameLogic.java
Handles core game mechanics and AI.

**Key Methods:**
- `startGame()` - Initiates game rounds
- `calculateRoundScores()` - Calculates round scores (public)
- `computerTurn(Player)` - Computer AI logic (public)

#### HighScoreTable.java
Manages high score persistence.

**Key Methods:**
- `addScore(String name, int score, int rounds)` - Records score
- `displayHighScores()` - Shows top 5 scores
- `getTopScores()` - Returns score list

#### Game.java
Main game controller and UI.

**Key Methods:**
- `main(String[] args)` - Entry point
- `getNumberOfPlayers(Scanner)` - Validates player count
- `getPlayerName(Scanner, int)` - Validates player names
- `getNumberOfRounds(Scanner)` - Validates round count


---

## 🧪 Testing

### Test Suite Overview

**Total Tests:** 10  
**Tests Passed:** 10 ✅  
**Success Rate:** 100%



**Output:**
```
========== HighSuit Game Test Suite ==========

Running CardTest...
  ✓ testCardInitialization

Running DeckTest...
  ✓ testDeckInitialization
  ✓ testShuffleDeck
  ✓ testDealCard
  ✓ testDealMultipleCards

Running PlayerTest...
  ✓ testScoreCalculation
  ✓ testUpdateHand

Running GameLogicTest...
  ✓ testHumanPlayerScore
  ✓ testComputerPlayerBonusSuitSelection
  ✓ testCardReplacement

========== Test Summary ==========
Tests Run:    10
Tests Passed: 10
Tests Failed: 0
==================================
✓ All tests passed!
```

#### Option 2: Maven
```bash
mvn clean test
```

#### Option 3: Gradle
```bash
gradle test
```

#### Option 4: Eclipse IDE
1. Right-click project
2. Select **Run As** → **JUnit Test**

### Test Categories

1. **CardTest** (1 test)
   - Card initialization and getters

2. **DeckTest** (4 tests)
   - Deck initialization
   - Shuffle functionality
   - Single and multiple card dealing

3. **PlayerTest** (2 tests)
   - Score calculation with bonus
   - Hand management

4. **GameLogicTest** (3 tests)
   - Round scoring
   - Computer AI selection
   - Card replacement