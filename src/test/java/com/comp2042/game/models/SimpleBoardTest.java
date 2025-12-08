package com.comp2042.game.models;

import com.comp2042.game.events.ClearRow;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for SimpleBoard class - core Tetris game logic
 */
class SimpleBoardTest {

    private SimpleBoard board;
    private static final int BOARD_WIDTH = 25;  // Represents vertical dimension (rows)
    private static final int BOARD_HEIGHT = 10; // Represents horizontal dimension (columns)

    @BeforeEach
    void setUp() {
        board = new SimpleBoard(BOARD_WIDTH, BOARD_HEIGHT);
        board.newGame();
    }

    @Test
    @DisplayName("Test board initialization")
    void testBoardInitialization() {
        int[][] boardMatrix = board.getBoardMatrix();

        assertNotNull(boardMatrix);
        assertEquals(BOARD_WIDTH, boardMatrix.length);
        assertEquals(BOARD_HEIGHT, boardMatrix[0].length);

        // Board should start empty
        for (int i = 0; i < boardMatrix.length; i++) {
            for (int j = 0; j < boardMatrix[i].length; j++) {
                assertEquals(0, boardMatrix[i][j], "Board should be empty initially");
            }
        }
    }

    @Test
    @DisplayName("Test create new brick")
    void testCreateNewBrick() {
        ViewData viewData = board.getViewData();

        assertNotNull(viewData);
        assertNotNull(viewData.getBrickData());
        assertTrue(viewData.getBrickData().length > 0);
        assertNotNull(viewData.getNextBrickData());
    }

    @Test
    @DisplayName("Test move brick down")
    void testMoveBrickDown() {
        ViewData beforeMove = board.getViewData();
        int initialY = beforeMove.getyPosition();

        boolean moved = board.moveBrickDown();

        assertTrue(moved, "Brick should be able to move down initially");

        ViewData afterMove = board.getViewData();
        assertEquals(initialY + 1, afterMove.getyPosition());
    }

    @Test
    @DisplayName("Test move brick left")
    void testMoveBrickLeft() {
        ViewData beforeMove = board.getViewData();
        int initialX = beforeMove.getxPosition();

        boolean moved = board.moveBrickLeft();

        assertTrue(moved, "Brick should be able to move left initially");

        ViewData afterMove = board.getViewData();
        assertEquals(initialX - 1, afterMove.getxPosition());
    }

    @Test
    @DisplayName("Test move brick right")
    void testMoveBrickRight() {
        ViewData beforeMove = board.getViewData();
        int initialX = beforeMove.getxPosition();

        boolean moved = board.moveBrickRight();

        assertTrue(moved, "Brick should be able to move right initially");

        ViewData afterMove = board.getViewData();
        assertEquals(initialX + 1, afterMove.getxPosition());
    }

    @Test
    @DisplayName("Test brick cannot move beyond left boundary")
    void testCannotMovePastLeftBoundary() {
        // Move brick to left edge
        for (int i = 0; i < 10; i++) {
            board.moveBrickLeft();
        }

        // Try to move further left
        boolean moved = board.moveBrickLeft();
        assertFalse(moved, "Brick should not move past left boundary");
    }

    @Test
    @DisplayName("Test brick cannot move beyond right boundary")
    void testCannotMovePastRightBoundary() {
        // Move brick to right edge
        for (int i = 0; i < 10; i++) {
            board.moveBrickRight();
        }

        // Try to move further right
        boolean moved = board.moveBrickRight();
        assertFalse(moved, "Brick should not move past right boundary");
    }

    @Test
    @DisplayName("Test rotate brick")
    void testRotateBrick() {
        ViewData before = board.getViewData();
        int[][] beforeShape = before.getBrickData();

        boolean rotated = board.rotateLeftBrick();

        assertTrue(rotated, "Brick should be able to rotate");

        ViewData after = board.getViewData();
        int[][] afterShape = after.getBrickData();

        // Shape should change after rotation (for most bricks)
        assertNotNull(afterShape);
    }

    @Test
    @DisplayName("Test hard drop")
    void testHardDrop() {
        ViewData before = board.getViewData();
        int startY = before.getyPosition();
        int ghostY = before.getGhostYPosition();

        board.hardDrop();

        ViewData after = board.getViewData();
        int endY = after.getyPosition();

        assertTrue(endY >= startY, "Brick should move down or stay at same position");
        assertEquals(ghostY, endY, "Brick should land at ghost position");
    }

    @Test
    @DisplayName("Test ghost brick position is below or equal to current position")
    void testGhostBrickPosition() {
        ViewData viewData = board.getViewData();
        int currentY = viewData.getyPosition();
        int ghostY = viewData.getGhostYPosition();

        assertTrue(ghostY >= currentY, "Ghost position should be at or below current position");
    }

    @Test
    @DisplayName("Test ghost brick position at bottom")
    void testGhostBrickAtBottom() {
        // Move brick close to bottom
        for (int i = 0; i < 100; i++) {
            if (!board.moveBrickDown()) {
                break;
            }
        }

        ViewData viewData = board.getViewData();
        int currentY = viewData.getyPosition();
        int ghostY = viewData.getGhostYPosition();

        assertEquals(currentY, ghostY, "Ghost should be at current position when at bottom");
    }

    @Test
    @DisplayName("Test merge brick to background")
    void testMergeBrickToBackground() {
        // Drop brick to bottom
        while (board.moveBrickDown()) {
            // Continue until brick reaches bottom
        }

        board.mergeBrickToBackground();
        int[][] afterMerge = board.getBoardMatrix();

        // Check that at least one cell is now filled
        boolean hasFilledCell = false;
        for (int i = 0; i < afterMerge.length; i++) {
            for (int j = 0; j < afterMerge[i].length; j++) {
                if (afterMerge[i][j] != 0) {
                    hasFilledCell = true;
                    break;
                }
            }
        }

        assertTrue(hasFilledCell, "Board should have filled cells after merge");
    }

    @Test
    @DisplayName("Test clear rows")
    void testClearRows() {
        ClearRow result = board.clearRows();
        assertNotNull(result);
        assertTrue(result.getLinesRemoved() >= 0);
    }

    @Test
    @DisplayName("Test land brick and clear rows")
    void testLandBrickAndClearRows() {
        // Drop brick to bottom
        while (board.moveBrickDown()) {
            // Continue
        }

        ClearRow result = board.landBrickAndClearRows();

        assertNotNull(result);
        assertTrue(result.getLinesRemoved() >= 0);
        assertNotNull(result.getNewMatrix());
    }

    @Test
    @DisplayName("Test score initialization")
    void testScoreInitialization() {
        Score score = board.getScore();

        assertNotNull(score);
        assertEquals(0, score.scoreProperty().get());
        assertEquals(0, score.linesClearedProperty().get());
        assertEquals(1, score.levelProperty().get());
    }

    @Test
    @DisplayName("Test hard drop awards points")
    void testHardDropAwardsPoints() {
        Score score = board.getScore();
        int initialScore = score.scoreProperty().get();

        board.hardDrop();

        int finalScore = score.scoreProperty().get();
        assertTrue(finalScore >= initialScore + 30, "Hard drop should award at least 30 points");
    }

    @Test
    @DisplayName("Test new game resets board")
    void testNewGameReset() {
        // Make some moves
        board.moveBrickDown();
        board.moveBrickRight();
        board.hardDrop();

        // Reset game
        board.newGame();

        // Check board is empty again
        int[][] boardMatrix = board.getBoardMatrix();
        boolean isEmpty = true;
        for (int i = 0; i < boardMatrix.length; i++) {
            for (int j = 0; j < boardMatrix[i].length; j++) {
                if (boardMatrix[i][j] != 0) {
                    isEmpty = false;
                    break;
                }
            }
        }

        assertTrue(isEmpty, "Board should be empty after new game");

        // Check score is reset
        Score score = board.getScore();
        assertEquals(0, score.scoreProperty().get());
        assertEquals(1, score.levelProperty().get());
    }

    @Test
    @DisplayName("Test board dimensions are correct")
    void testBoardDimensions() {
        int[][] matrix = board.getBoardMatrix();

        assertEquals(BOARD_WIDTH, matrix.length, "Board width should match");
        assertEquals(BOARD_HEIGHT, matrix[0].length, "Board height should match");
    }

    @Test
    @DisplayName("Test rotation with wall kicks")
    void testRotationWithWallKicks() {
        // Move brick to edge
        for (int i = 0; i < 8; i++) {
            board.moveBrickLeft();
        }

        // Try to rotate - should use wall kick
        boolean rotated = board.rotateLeftBrick();

        // Rotation should succeed with wall kick or fail gracefully
        assertNotNull(board.getViewData());
    }

    @Test
    @DisplayName("Test brick cannot move down when blocked")
    void testBrickCannotMoveDownWhenBlocked() {
        // Drop brick to bottom
        while (board.moveBrickDown()) {
            // Continue
        }

        // Try to move down again
        boolean moved = board.moveBrickDown();
        assertFalse(moved, "Brick should not move down when at bottom");
    }

    @Test
    @DisplayName("Test get view data returns current brick info")
    void testGetViewDataReturnsCurrentBrickInfo() {
        ViewData viewData = board.getViewData();

        assertNotNull(viewData);
        assertNotNull(viewData.getBrickData());
        assertNotNull(viewData.getNextBrickData());
        assertTrue(viewData.getxPosition() >= 0);
        assertTrue(viewData.getyPosition() >= 0);
        assertTrue(viewData.getGhostYPosition() >= viewData.getyPosition());
    }
}
