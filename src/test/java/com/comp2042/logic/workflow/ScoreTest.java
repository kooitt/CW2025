package com.comp2042.logic.workflow;

import com.comp2042.game.models.Score;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Score class - game scoring and level progression
 */
class ScoreTest {

    private Score score;

    @BeforeEach
    void setUp() {
        score = new Score();
    }

    @Test
    @DisplayName("Test score initializes to 0")
    void testScoreInitialization() {
        assertEquals(0, score.scoreProperty().get());
    }

    @Test
    @DisplayName("Test lines cleared initializes to 0")
    void testLinesClearedInitialization() {
        assertEquals(0, score.linesClearedProperty().get());
    }

    @Test
    @DisplayName("Test level initializes to 1")
    void testLevelInitialization() {
        assertEquals(1, score.levelProperty().get());
    }

    @Test
    @DisplayName("Test add score increases total")
    void testAddScore() {
        score.add(100);
        assertEquals(100, score.scoreProperty().get());

        score.add(50);
        assertEquals(150, score.scoreProperty().get());
    }

    @Test
    @DisplayName("Test add score with negative value")
    void testAddNegativeScore() {
        score.add(100);
        score.add(-50);
        assertEquals(50, score.scoreProperty().get());
    }

    @Test
    @DisplayName("Test add lines cleared updates total")
    void testAddLinesCleared() {
        score.addLinesCleared(1);
        assertEquals(1, score.linesClearedProperty().get());

        score.addLinesCleared(3);
        assertEquals(4, score.linesClearedProperty().get());
    }

    @Test
    @DisplayName("Test level increases after 10 lines")
    void testLevelIncreasesAfter10Lines() {
        assertEquals(1, score.levelProperty().get());

        score.addLinesCleared(10);
        assertEquals(2, score.levelProperty().get());
    }

    @Test
    @DisplayName("Test level progression formula: (lines / 10) + 1")
    void testLevelProgressionFormula() {
        // 0-9 lines = level 1
        score.addLinesCleared(5);
        assertEquals(1, score.levelProperty().get());

        // 10-19 lines = level 2
        score.addLinesCleared(5);
        assertEquals(2, score.levelProperty().get());

        // 20-29 lines = level 3
        score.addLinesCleared(10);
        assertEquals(3, score.levelProperty().get());

        // 50-59 lines = level 6
        score.addLinesCleared(30);
        assertEquals(6, score.levelProperty().get());
    }

    @Test
    @DisplayName("Test level at 100 lines cleared")
    void testLevelAt100Lines() {
        score.addLinesCleared(100);
        assertEquals(11, score.levelProperty().get()); // (100 / 10) + 1
    }

    @Test
    @DisplayName("Test reset clears all values")
    void testResetClearsAllValues() {
        score.add(1000);
        score.addLinesCleared(25);

        score.reset();

        assertEquals(0, score.scoreProperty().get());
        assertEquals(0, score.linesClearedProperty().get());
        assertEquals(1, score.levelProperty().get());
    }

    @Test
    @DisplayName("Test multiple score additions accumulate")
    void testMultipleScoreAdditions() {
        int total = 0;
        for (int i = 1; i <= 10; i++) {
            score.add(i * 10);
            total += i * 10;
        }
        assertEquals(total, score.scoreProperty().get());
        assertEquals(550, score.scoreProperty().get()); // 10+20+30...+100
    }

    @Test
    @DisplayName("Test score property is observable")
    void testScorePropertyObservable() {
        final int[] observedValue = {0};
        score.scoreProperty().addListener((obs, oldVal, newVal) -> {
            observedValue[0] = newVal.intValue();
        });

        score.add(42);
        assertEquals(42, observedValue[0]);

        score.add(8);
        assertEquals(50, observedValue[0]);
    }

    @Test
    @DisplayName("Test lines cleared property is observable")
    void testLinesClearedPropertyObservable() {
        final int[] observedValue = {0};
        score.linesClearedProperty().addListener((obs, oldVal, newVal) -> {
            observedValue[0] = newVal.intValue();
        });

        score.addLinesCleared(5);
        assertEquals(5, observedValue[0]);
    }

    @Test
    @DisplayName("Test level property is observable")
    void testLevelPropertyObservable() {
        final int[] observedValue = {1};
        score.levelProperty().addListener((obs, oldVal, newVal) -> {
            observedValue[0] = newVal.intValue();
        });

        score.addLinesCleared(10);
        assertEquals(2, observedValue[0]);
    }

    @Test
    @DisplayName("Test level never decreases")
    void testLevelNeverDecreases() {
        score.addLinesCleared(30); // Level 4
        int currentLevel = score.levelProperty().get();

        score.addLinesCleared(5); // Total 35, still level 4
        assertTrue(score.levelProperty().get() >= currentLevel);
    }

    @Test
    @DisplayName("Test adding zero lines has no effect")
    void testAddingZeroLines() {
        score.add(100);
        score.addLinesCleared(5);

        int initialScore = score.scoreProperty().get();
        int initialLines = score.linesClearedProperty().get();
        int initialLevel = score.levelProperty().get();

        score.addLinesCleared(0);

        assertEquals(initialScore, score.scoreProperty().get());
        assertEquals(initialLines, score.linesClearedProperty().get());
        assertEquals(initialLevel, score.levelProperty().get());
    }

    @Test
    @DisplayName("Test large score values")
    void testLargeScoreValues() {
        score.add(1000000);
        assertEquals(1000000, score.scoreProperty().get());

        score.add(1000000);
        assertEquals(2000000, score.scoreProperty().get());
    }

    @Test
    @DisplayName("Test tetris scoring scenario")
    void testTetrisScenario() {
        // Simulate Tetris (4 lines cleared): 50 * 4^2 = 800 points
        score.add(800);
        score.addLinesCleared(4);

        assertEquals(800, score.scoreProperty().get());
        assertEquals(4, score.linesClearedProperty().get());
        assertEquals(1, score.levelProperty().get());

        // Another Tetris
        score.add(800);
        score.addLinesCleared(4);

        assertEquals(1600, score.scoreProperty().get());
        assertEquals(8, score.linesClearedProperty().get());
        assertEquals(1, score.levelProperty().get());

        // One more to reach level 2
        score.add(800);
        score.addLinesCleared(4);

        assertEquals(2400, score.scoreProperty().get());
        assertEquals(12, score.linesClearedProperty().get());
        assertEquals(2, score.levelProperty().get());
    }

    @Test
    @DisplayName("Test single line clear scenario")
    void testSingleLineClearScenario() {
        // Single line: 50 * 1^2 = 50 points
        score.add(50);
        score.addLinesCleared(1);

        assertEquals(50, score.scoreProperty().get());
        assertEquals(1, score.linesClearedProperty().get());
        assertEquals(1, score.levelProperty().get());
    }

    @Test
    @DisplayName("Test double line clear scenario")
    void testDoubleLineClearScenario() {
        // Double: 50 * 2^2 = 200 points
        score.add(200);
        score.addLinesCleared(2);

        assertEquals(200, score.scoreProperty().get());
        assertEquals(2, score.linesClearedProperty().get());
        assertEquals(1, score.levelProperty().get());
    }

    @Test
    @DisplayName("Test triple line clear scenario")
    void testTripleLineClearScenario() {
        // Triple: 50 * 3^2 = 450 points
        score.add(450);
        score.addLinesCleared(3);

        assertEquals(450, score.scoreProperty().get());
        assertEquals(3, score.linesClearedProperty().get());
        assertEquals(1, score.levelProperty().get());
    }

    @Test
    @DisplayName("Test hard drop bonus")
    void testHardDropBonus() {
        // Hard drop awards 30 points
        score.add(30);
        assertEquals(30, score.scoreProperty().get());

        // Multiple hard drops
        score.add(30);
        score.add(30);
        assertEquals(90, score.scoreProperty().get());
    }

    @Test
    @DisplayName("Test level boundaries")
    void testLevelBoundaries() {
        // 9 lines = level 1
        score.addLinesCleared(9);
        assertEquals(1, score.levelProperty().get());

        // 10 lines = level 2
        score.addLinesCleared(1);
        assertEquals(2, score.levelProperty().get());

        // 19 lines = level 2
        score.addLinesCleared(9);
        assertEquals(2, score.levelProperty().get());

        // 20 lines = level 3
        score.addLinesCleared(1);
        assertEquals(3, score.levelProperty().get());
    }
}
