package com.comp2042.logic.bricks;

import com.comp2042.utils.BrickRotator;
import com.comp2042.utils.NextShapeInfo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for BrickRotator class
 */
class BrickRotatorTest {

    private BrickRotator rotator;

    @BeforeEach
    void setUp() {
        rotator = new BrickRotator();
    }

    @Test
    @DisplayName("Test rotator with I-brick")
    void testRotatorWithIBrick() {
        Brick iBrick = new IBrick();
        rotator.setBrick(iBrick);

        int[][] firstShape = rotator.getCurrentShape();
        assertNotNull(firstShape);

        // Get next shape
        NextShapeInfo nextInfo = rotator.getNextShape();
        assertNotNull(nextInfo);
        assertNotNull(nextInfo.getShape());
        assertEquals(1, nextInfo.getPosition());

        // Apply rotation
        rotator.setCurrentShape(nextInfo.getPosition());
        int[][] secondShape = rotator.getCurrentShape();

        // I-brick has 2 rotations, so shapes should be different
        assertNotEquals(firstShape, secondShape);
    }

    @Test
    @DisplayName("Test rotator cycles through all rotations")
    void testRotatorCycles() {
        Brick tBrick = new TBrick();
        rotator.setBrick(tBrick);

        // T-brick has 4 rotations (0, 1, 2, 3)
        // After rotating from position 3, next should be 0
        rotator.setCurrentShape(3);
        NextShapeInfo nextInfo = rotator.getNextShape();
        assertEquals(0, nextInfo.getPosition(), "After position 3, should wrap to 0");
    }

    @Test
    @DisplayName("Test setBrick resets rotation to 0")
    void testSetBrickResetsRotation() {
        Brick brick1 = new TBrick();
        rotator.setBrick(brick1);

        // Rotate a few times
        NextShapeInfo next1 = rotator.getNextShape();
        rotator.setCurrentShape(next1.getPosition());
        NextShapeInfo next2 = rotator.getNextShape();
        rotator.setCurrentShape(next2.getPosition());

        // Set a new brick
        Brick brick2 = new LBrick();
        rotator.setBrick(brick2);

        // Should be at rotation 0
        NextShapeInfo nextInfo = rotator.getNextShape();
        assertEquals(1, nextInfo.getPosition(), "Setting new brick should reset to position 0");
    }

    @Test
    @DisplayName("Test get current shape returns valid matrix")
    void testGetCurrentShapeReturnsValidMatrix() {
        Brick brick = new OBrick();
        rotator.setBrick(brick);

        int[][] shape = rotator.getCurrentShape();

        assertNotNull(shape);
        assertTrue(shape.length > 0);
        assertTrue(shape[0].length > 0);
    }

    @Test
    @DisplayName("Test get next shape doesn't modify current shape")
    void testGetNextShapeDoesntModifyCurrent() {
        Brick brick = new JBrick();
        rotator.setBrick(brick);

        int[][] currentBefore = rotator.getCurrentShape();
        rotator.getNextShape();
        int[][] currentAfter = rotator.getCurrentShape();

        // Getting next shape should not change current shape
        assertArrayEquals(currentBefore[0], currentAfter[0]);
    }

    @Test
    @DisplayName("Test all brick types can be rotated")
    void testAllBrickTypesCanRotate() {
        Brick[] bricks = {
            new IBrick(),
            new JBrick(),
            new LBrick(),
            new OBrick(),
            new SBrick(),
            new TBrick(),
            new ZBrick()
        };

        for (Brick brick : bricks) {
            rotator.setBrick(brick);

            int[][] initialShape = rotator.getCurrentShape();
            assertNotNull(initialShape, "Initial shape should not be null for " + brick.getClass().getSimpleName());

            NextShapeInfo nextInfo = rotator.getNextShape();
            assertNotNull(nextInfo, "Next shape info should not be null for " + brick.getClass().getSimpleName());
            assertNotNull(nextInfo.getShape(), "Next shape should not be null for " + brick.getClass().getSimpleName());
        }
    }

    @Test
    @DisplayName("Test rotation position increments correctly")
    void testRotationPositionIncrements() {
        Brick brick = new TBrick();
        rotator.setBrick(brick);

        // Start at position 0
        NextShapeInfo info1 = rotator.getNextShape();
        assertEquals(1, info1.getPosition());

        rotator.setCurrentShape(1);
        NextShapeInfo info2 = rotator.getNextShape();
        assertEquals(2, info2.getPosition());

        rotator.setCurrentShape(2);
        NextShapeInfo info3 = rotator.getNextShape();
        assertEquals(3, info3.getPosition());

        rotator.setCurrentShape(3);
        NextShapeInfo info4 = rotator.getNextShape();
        assertEquals(0, info4.getPosition(), "Should wrap back to 0");
    }

    @Test
    @DisplayName("Test O-brick rotation returns same shape")
    void testOBrickRotation() {
        Brick oBrick = new OBrick();
        rotator.setBrick(oBrick);

        int[][] firstShape = rotator.getCurrentShape();
        NextShapeInfo nextInfo = rotator.getNextShape();
        int[][] nextShape = nextInfo.getShape();

        // O-brick should look the same after rotation
        assertEquals(firstShape.length, nextShape.length);
        assertEquals(firstShape[0].length, nextShape[0].length);
    }

    @Test
    @DisplayName("Test I-brick has 2 rotation states")
    void testIBrickRotationStates() {
        Brick iBrick = new IBrick();
        rotator.setBrick(iBrick);

        // Get first rotation
        NextShapeInfo rotation1 = rotator.getNextShape();
        assertEquals(1, rotation1.getPosition());

        rotator.setCurrentShape(1);

        // Get second rotation (should wrap to 0)
        NextShapeInfo rotation2 = rotator.getNextShape();
        assertEquals(0, rotation2.getPosition());
    }

    @Test
    @DisplayName("Test T-brick has 4 rotation states")
    void testTBrickRotationStates() {
        Brick tBrick = new TBrick();
        rotator.setBrick(tBrick);

        int[] positions = new int[5];
        positions[0] = 0; // Start position

        for (int i = 1; i <= 4; i++) {
            NextShapeInfo nextInfo = rotator.getNextShape();
            positions[i] = nextInfo.getPosition();
            rotator.setCurrentShape(nextInfo.getPosition());
        }

        // Should cycle through 0, 1, 2, 3, 0
        assertEquals(1, positions[1]);
        assertEquals(2, positions[2]);
        assertEquals(3, positions[3]);
        assertEquals(0, positions[4]);
    }

    @Test
    @DisplayName("Test setCurrentShape updates position")
    void testSetCurrentShapeUpdatesPosition() {
        Brick brick = new LBrick();
        rotator.setBrick(brick);

        rotator.setCurrentShape(2);
        NextShapeInfo nextInfo = rotator.getNextShape();

        assertEquals(3, nextInfo.getPosition());
    }

    @Test
    @DisplayName("Test rotation maintains brick block count")
    void testRotationMaintainsBlockCount() {
        Brick brick = new TBrick();
        rotator.setBrick(brick);

        int[][] initialShape = rotator.getCurrentShape();
        int initialBlocks = countBlocks(initialShape);

        // Rotate and count blocks again
        NextShapeInfo nextInfo = rotator.getNextShape();
        rotator.setCurrentShape(nextInfo.getPosition());
        int[][] rotatedShape = rotator.getCurrentShape();
        int rotatedBlocks = countBlocks(rotatedShape);

        assertEquals(initialBlocks, rotatedBlocks, "Block count should remain same after rotation");
        assertEquals(4, rotatedBlocks, "Tetromino should have 4 blocks");
    }

    private int countBlocks(int[][] shape) {
        int count = 0;
        for (int[] row : shape) {
            for (int cell : row) {
                if (cell != 0) count++;
            }
        }
        return count;
    }

    @Test
    @DisplayName("Test multiple setBrick calls reset correctly")
    void testMultipleSetBrickCalls() {
        Brick brick1 = new IBrick();
        rotator.setBrick(brick1);
        rotator.setCurrentShape(1);

        Brick brick2 = new TBrick();
        rotator.setBrick(brick2);

        // Should be back at position 0
        NextShapeInfo nextInfo = rotator.getNextShape();
        assertEquals(1, nextInfo.getPosition());
    }

    @Test
    @DisplayName("Test getNextShape returns correct shape data")
    void testGetNextShapeReturnsCorrectData() {
        Brick brick = new JBrick();
        rotator.setBrick(brick);

        NextShapeInfo nextInfo = rotator.getNextShape();

        assertNotNull(nextInfo);
        assertNotNull(nextInfo.getShape());
        assertTrue(nextInfo.getPosition() >= 0);
        assertTrue(nextInfo.getShape().length > 0);
        assertTrue(nextInfo.getShape()[0].length > 0);
    }

    @Test
    @DisplayName("Test S-brick rotation cycle")
    void testSBrickRotationCycle() {
        Brick sBrick = new SBrick();
        rotator.setBrick(sBrick);

        // S-brick has 2 rotations
        NextShapeInfo first = rotator.getNextShape();
        assertEquals(1, first.getPosition());

        rotator.setCurrentShape(1);
        NextShapeInfo second = rotator.getNextShape();
        assertEquals(0, second.getPosition(), "Should wrap back to 0");
    }

    @Test
    @DisplayName("Test Z-brick rotation cycle")
    void testZBrickRotationCycle() {
        Brick zBrick = new ZBrick();
        rotator.setBrick(zBrick);

        // Z-brick has 2 rotations
        NextShapeInfo first = rotator.getNextShape();
        assertEquals(1, first.getPosition());

        rotator.setCurrentShape(1);
        NextShapeInfo second = rotator.getNextShape();
        assertEquals(0, second.getPosition(), "Should wrap back to 0");
    }

    @Test
    @DisplayName("Test L-brick rotation cycle")
    void testLBrickRotationCycle() {
        Brick lBrick = new LBrick();
        rotator.setBrick(lBrick);

        // L-brick has 4 rotations (0, 1, 2, 3)
        // After rotating from position 3, next should be 0
        rotator.setCurrentShape(3);
        NextShapeInfo afterCycle = rotator.getNextShape();
        assertEquals(0, afterCycle.getPosition(), "After position 3, should wrap to 0");
    }

    @Test
    @DisplayName("Test J-brick rotation cycle")
    void testJBrickRotationCycle() {
        Brick jBrick = new JBrick();
        rotator.setBrick(jBrick);

        // J-brick has 4 rotations (0, 1, 2, 3)
        // After rotating from position 3, next should be 0
        rotator.setCurrentShape(3);
        NextShapeInfo afterCycle = rotator.getNextShape();
        assertEquals(0, afterCycle.getPosition(), "After position 3, should wrap to 0");
    }
}
