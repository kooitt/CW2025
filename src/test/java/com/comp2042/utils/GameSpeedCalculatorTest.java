package com.comp2042.utils;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for GameSpeedCalculator utility class
 */
class GameSpeedCalculatorTest {

    @Test
    @DisplayName("Test base speed at level 1")
    void testBaseSpeedAtLevel1() {
        double speed = GameSpeedCalculator.calculateSpeed(1);
        assertEquals(400.0, speed, 0.01);
    }

    @Test
    @DisplayName("Test speed decreases with level")
    void testSpeedDecreasesWithLevel() {
        double level1Speed = GameSpeedCalculator.calculateSpeed(1);
        double level2Speed = GameSpeedCalculator.calculateSpeed(2);
        double level3Speed = GameSpeedCalculator.calculateSpeed(3);

        assertTrue(level2Speed < level1Speed);
        assertTrue(level3Speed < level2Speed);
    }

    @Test
    @DisplayName("Test speed at level 2")
    void testSpeedAtLevel2() {
        double speed = GameSpeedCalculator.calculateSpeed(2);
        assertEquals(370.0, speed, 0.01); // 400 - 30
    }

    @Test
    @DisplayName("Test speed at level 5")
    void testSpeedAtLevel5() {
        double speed = GameSpeedCalculator.calculateSpeed(5);
        assertEquals(280.0, speed, 0.01); // 400 - (4 * 30)
    }

    @Test
    @DisplayName("Test minimum speed cap at high levels")
    void testMinimumSpeedCap() {
        // Level 11: 400 - (10 * 30) = 100
        double level11Speed = GameSpeedCalculator.calculateSpeed(11);
        assertEquals(100.0, level11Speed, 0.01);

        // Level 15 should still be 100 (minimum)
        double level15Speed = GameSpeedCalculator.calculateSpeed(15);
        assertEquals(100.0, level15Speed, 0.01);

        // Level 20 should still be 100 (minimum)
        double level20Speed = GameSpeedCalculator.calculateSpeed(20);
        assertEquals(100.0, level20Speed, 0.01);
    }

    @Test
    @DisplayName("Test speed never goes below minimum")
    void testSpeedNeverBelowMinimum() {
        for (int level = 1; level <= 100; level++) {
            double speed = GameSpeedCalculator.calculateSpeed(level);
            assertTrue(speed >= 100.0, "Speed should never go below 100ms at level " + level);
        }
    }

    @Test
    @DisplayName("Test speed formula: 400 - (level-1) * 30")
    void testSpeedFormula() {
        // Test various levels
        assertEquals(400.0, GameSpeedCalculator.calculateSpeed(1), 0.01);  // 400 - 0*30
        assertEquals(340.0, GameSpeedCalculator.calculateSpeed(3), 0.01);  // 400 - 2*30
        assertEquals(250.0, GameSpeedCalculator.calculateSpeed(6), 0.01);  // 400 - 5*30
        assertEquals(100.0, GameSpeedCalculator.calculateSpeed(11), 0.01); // 400 - 10*30 = 100 (min)
    }

    @Test
    @DisplayName("Test speed at level 10 is just above minimum")
    void testSpeedAtLevel10() {
        double speed = GameSpeedCalculator.calculateSpeed(10);
        assertEquals(130.0, speed, 0.01); // 400 - 9*30 = 130
        assertTrue(speed > 100.0);
    }

    @Test
    @DisplayName("Test constructor throws exception")
    void testConstructorThrowsException() {
        assertThrows(java.lang.reflect.InvocationTargetException.class, () -> {
            // Use reflection to try to instantiate
            java.lang.reflect.Constructor<GameSpeedCalculator> constructor =
                GameSpeedCalculator.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            constructor.newInstance();
        });
    }

    @Test
    @DisplayName("Test speed is always positive")
    void testSpeedIsAlwaysPositive() {
        for (int level = 1; level <= 50; level++) {
            double speed = GameSpeedCalculator.calculateSpeed(level);
            assertTrue(speed > 0, "Speed should be positive at level " + level);
        }
    }

    @Test
    @DisplayName("Test speed decrease is linear until minimum")
    void testSpeedDecreaseIsLinear() {
        double previousSpeed = GameSpeedCalculator.calculateSpeed(1);

        for (int level = 2; level <= 10; level++) {
            double currentSpeed = GameSpeedCalculator.calculateSpeed(level);
            double decrease = previousSpeed - currentSpeed;
            assertEquals(30.0, decrease, 0.01, "Speed should decrease by 30ms per level");
            previousSpeed = currentSpeed;
        }
    }

    @Test
    @DisplayName("Test level 0 behavior")
    void testLevel0() {
        // Level 0: 400 - (-1 * 30) = 430
        double speed = GameSpeedCalculator.calculateSpeed(0);
        assertEquals(430.0, speed, 0.01);
    }

    @Test
    @DisplayName("Test negative level behavior")
    void testNegativeLevel() {
        // Level -1: 400 - (-2 * 30) = 460
        double speed = GameSpeedCalculator.calculateSpeed(-1);
        assertEquals(460.0, speed, 0.01);
    }
}
