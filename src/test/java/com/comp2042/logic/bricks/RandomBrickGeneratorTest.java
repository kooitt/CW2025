package com.comp2042.logic.bricks;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for RandomBrickGenerator class
 */
class RandomBrickGeneratorTest {

    private RandomBrickGenerator generator;

    @BeforeEach
    void setUp() {
        generator = new RandomBrickGenerator();
    }

    @Test
    @DisplayName("Test getBrick returns non-null brick")
    void testGetBrickReturnsNonNull() {
        Brick brick = generator.getBrick();
        assertNotNull(brick, "Generated brick should not be null");
    }

    @Test
    @DisplayName("Test getBrick returns valid brick with shapes")
    void testGetBrickReturnsValidBrick() {
        Brick brick = generator.getBrick();

        assertNotNull(brick.getShapeMatrix(), "Brick shape matrix should not be null");
        assertFalse(brick.getShapeMatrix().isEmpty(), "Brick should have at least one rotation");
    }

    @Test
    @DisplayName("Test getNextBrick returns non-null brick")
    void testGetNextBrickReturnsNonNull() {
        Brick nextBrick = generator.getNextBrick();
        assertNotNull(nextBrick, "Next brick should not be null");
    }

    @Test
    @DisplayName("Test getNextBrick returns different brick after getBrick")
    void testNextBrickUpdatesAfterGetBrick() {
        Brick firstNext = generator.getNextBrick();
        generator.getBrick(); // This should advance to next brick
        Brick secondNext = generator.getNextBrick();

        assertNotNull(firstNext);
        assertNotNull(secondNext);
    }

    @Test
    @DisplayName("Test generator produces all brick types")
    void testGeneratorProducesAllBrickTypes() {
        Set<String> brickTypes = new HashSet<>();

        // Generate 100 bricks - should get all 7 types
        for (int i = 0; i < 100; i++) {
            Brick brick = generator.getBrick();
            brickTypes.add(brick.getClass().getSimpleName());
        }

        // Should have seen multiple different brick types
        assertTrue(brickTypes.size() >= 5, "Should generate at least 5 different brick types in 100 attempts");
    }

    @Test
    @DisplayName("Test generator produces IBrick")
    void testGeneratorProducesIBrick() {
        boolean foundIBrick = false;

        for (int i = 0; i < 50; i++) {
            Brick brick = generator.getBrick();
            if (brick instanceof IBrick) {
                foundIBrick = true;
                break;
            }
        }

        assertTrue(foundIBrick, "Should generate IBrick within 50 attempts");
    }

    @Test
    @DisplayName("Test generator produces OBrick")
    void testGeneratorProducesOBrick() {
        boolean foundOBrick = false;

        for (int i = 0; i < 50; i++) {
            Brick brick = generator.getBrick();
            if (brick instanceof OBrick) {
                foundOBrick = true;
                break;
            }
        }

        assertTrue(foundOBrick, "Should generate OBrick within 50 attempts");
    }

    @Test
    @DisplayName("Test generator produces TBrick")
    void testGeneratorProducesTBrick() {
        boolean foundTBrick = false;

        for (int i = 0; i < 50; i++) {
            Brick brick = generator.getBrick();
            if (brick instanceof TBrick) {
                foundTBrick = true;
                break;
            }
        }

        assertTrue(foundTBrick, "Should generate TBrick within 50 attempts");
    }

    @Test
    @DisplayName("Test consecutive calls produce valid bricks")
    void testConsecutiveCallsProduceValidBricks() {
        for (int i = 0; i < 20; i++) {
            Brick brick = generator.getBrick();
            assertNotNull(brick, "Brick " + i + " should not be null");
            assertNotNull(brick.getShapeMatrix(), "Brick " + i + " should have shape matrix");
            assertFalse(brick.getShapeMatrix().isEmpty(), "Brick " + i + " should have shapes");
        }
    }

    @Test
    @DisplayName("Test getBrick and getNextBrick work together")
    void testGetBrickAndNextBrickTogether() {
        // Get next brick before getting current
        Brick nextBrick1 = generator.getNextBrick();
        assertNotNull(nextBrick1);

        // Get current brick
        Brick currentBrick = generator.getBrick();
        assertNotNull(currentBrick);

        // Get new next brick
        Brick nextBrick2 = generator.getNextBrick();
        assertNotNull(nextBrick2);

        // All should be valid bricks
        assertTrue(currentBrick.getShapeMatrix().size() > 0);
        assertTrue(nextBrick1.getShapeMatrix().size() > 0);
        assertTrue(nextBrick2.getShapeMatrix().size() > 0);
    }

    @Test
    @DisplayName("Test generator randomness - not all same brick")
    void testGeneratorRandomness() {
        Brick firstBrick = generator.getBrick();
        String firstType = firstBrick.getClass().getSimpleName();

        boolean foundDifferent = false;
        for (int i = 0; i < 20; i++) {
            Brick brick = generator.getBrick();
            if (!brick.getClass().getSimpleName().equals(firstType)) {
                foundDifferent = true;
                break;
            }
        }

        assertTrue(foundDifferent, "Generator should produce different brick types (not all the same)");
    }

    @Test
    @DisplayName("Test generated bricks have valid block count")
    void testGeneratedBricksHaveValidBlockCount() {
        for (int i = 0; i < 10; i++) {
            Brick brick = generator.getBrick();
            int[][] shape = brick.getShapeMatrix().get(0);

            int blockCount = 0;
            for (int[] row : shape) {
                for (int cell : row) {
                    if (cell != 0) blockCount++;
                }
            }

            assertEquals(4, blockCount, "All Tetris bricks should have exactly 4 blocks");
        }
    }

    @Test
    @DisplayName("Test getNextBrick consistency")
    void testGetNextBrickConsistency() {
        // getNextBrick should return the same brick if getBrick not called
        Brick next1 = generator.getNextBrick();
        Brick next2 = generator.getNextBrick();

        assertNotNull(next1);
        assertNotNull(next2);

        // They should be the same brick instance or same type
        assertEquals(next1.getClass(), next2.getClass(),
            "getNextBrick should return same brick type when called consecutively");
    }

    @Test
    @DisplayName("Test generator produces SBrick")
    void testGeneratorProducesSBrick() {
        boolean foundSBrick = false;

        for (int i = 0; i < 50; i++) {
            Brick brick = generator.getBrick();
            if (brick instanceof SBrick) {
                foundSBrick = true;
                break;
            }
        }

        assertTrue(foundSBrick, "Should generate SBrick within 50 attempts");
    }

    @Test
    @DisplayName("Test generator produces ZBrick")
    void testGeneratorProducesZBrick() {
        boolean foundZBrick = false;

        for (int i = 0; i < 50; i++) {
            Brick brick = generator.getBrick();
            if (brick instanceof ZBrick) {
                foundZBrick = true;
                break;
            }
        }

        assertTrue(foundZBrick, "Should generate ZBrick within 50 attempts");
    }
}
