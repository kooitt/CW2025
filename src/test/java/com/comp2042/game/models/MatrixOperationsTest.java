package com.comp2042.game.models;

import com.comp2042.game.events.ClearRow;
import com.comp2042.utils.MatrixOperations;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for MatrixOperations utility class
 */
class MatrixOperationsTest {

    @Test
    @DisplayName("Test intersect - should detect collision with filled cells")
    void testIntersect_WithFilledCell() {
        int[][] matrix = {
                {0, 0, 0},
                {0, 1, 0},
                {0, 0, 0}
        };
        int[][] brick = {
                {1}
        };

        // Should intersect when brick overlaps with filled cell
        assertTrue(MatrixOperations.intersect(matrix, brick, 1, 1));
    }

    @Test
    @DisplayName("Test intersect - should not detect collision with empty cells")
    void testIntersect_WithEmptyCell() {
        int[][] matrix = {
                {0, 0, 0},
                {0, 1, 0},
                {0, 0, 0}
        };
        int[][] brick = {
                {1}
        };

        // Should not intersect when brick is in empty cell
        assertFalse(MatrixOperations.intersect(matrix, brick, 0, 0));
    }

    @Test
    @DisplayName("Test intersect - should detect out of bounds collision")
    void testIntersect_OutOfBounds() {
        int[][] matrix = {
                {0, 0, 0},
                {0, 0, 0},
                {0, 0, 0}
        };
        int[][] brick = {
                {1, 1},
                {1, 1}
        };

        // Should detect collision when brick goes out of bounds
        assertTrue(MatrixOperations.intersect(matrix, brick, -1, 0)); // Left bound
        assertTrue(MatrixOperations.intersect(matrix, brick, 2, 0));  // Right bound
        assertTrue(MatrixOperations.intersect(matrix, brick, 0, 2));  // Bottom bound
    }

    @Test
    @DisplayName("Test intersect - complex brick shape")
    void testIntersect_ComplexShape() {
        int[][] matrix = {
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 1, 1, 0},
                {0, 0, 0, 0}
        };
        // T-shaped brick (4x4 to match actual brick format)
        int[][] brick = {
                {0, 1, 0, 0},
                {1, 1, 1, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        // Should detect intersection with complex shapes
        assertTrue(MatrixOperations.intersect(matrix, brick, 0, 1));
        assertFalse(MatrixOperations.intersect(matrix, brick, 0, 0));
    }

    @Test
    @DisplayName("Test copy - should create independent copy")
    void testCopy_IndependentCopy() {
        int[][] original = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        int[][] copy = MatrixOperations.copy(original);

        // Verify values are copied
        assertArrayEquals(original[0], copy[0]);
        assertArrayEquals(original[1], copy[1]);
        assertArrayEquals(original[2], copy[2]);

        // Modify copy and verify original is unchanged
        copy[1][1] = 99;
        assertEquals(5, original[1][1]);
        assertEquals(99, copy[1][1]);
    }

    @Test
    @DisplayName("Test merge - should combine matrix and brick")
    void testMerge_BasicMerge() {
        int[][] matrix = {
                {0, 0, 0},
                {0, 0, 0},
                {0, 0, 0}
        };
        int[][] brick = {
                {1, 1},
                {1, 0}
        };

        int[][] result = MatrixOperations.merge(matrix, brick, 0, 0);

        assertEquals(1, result[0][0]);
        assertEquals(1, result[0][1]);
        assertEquals(1, result[1][0]);
        assertEquals(0, result[1][1]);
        assertEquals(0, result[2][2]);
    }

    @Test
    @DisplayName("Test merge - should not modify original matrix")
    void testMerge_OriginalUnmodified() {
        int[][] matrix = {
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        int[][] brick = {
                {1, 1, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        MatrixOperations.merge(matrix, brick, 1, 1);

        // Original should remain unchanged
        assertEquals(0, matrix[1][1]);
        assertEquals(0, matrix[1][2]);
    }

    @Test
    @DisplayName("Test checkRemoving - should clear full rows")
    void testCheckRemoving_FullRow() {
        int[][] matrix = {
                {0, 0, 0},
                {1, 1, 1},
                {0, 1, 0}
        };

        ClearRow result = MatrixOperations.checkRemoving(matrix);

        assertEquals(1, result.getLinesRemoved());
        assertEquals(50, result.getScoreBonus()); // 50 * 1^2
        assertTrue(result.getClearedRowIndices().contains(1));

        // New matrix should have row cleared and pushed down
        int[][] newMatrix = result.getNewMatrix();
        assertEquals(0, newMatrix[0][0]);
        assertEquals(0, newMatrix[1][1]);
        assertEquals(1, newMatrix[2][1]); // Previous row 2 moved down
    }

    @Test
    @DisplayName("Test checkRemoving - should handle multiple full rows")
    void testCheckRemoving_MultipleRows() {
        int[][] matrix = {
                {1, 1, 1},
                {1, 1, 1},
                {0, 1, 0}
        };

        ClearRow result = MatrixOperations.checkRemoving(matrix);

        assertEquals(2, result.getLinesRemoved());
        assertEquals(200, result.getScoreBonus()); // 50 * 2^2
        assertEquals(2, result.getClearedRowIndices().size());
    }

    @Test
    @DisplayName("Test checkRemoving - should return zero for no full rows")
    void testCheckRemoving_NoFullRows() {
        int[][] matrix = {
                {0, 0, 0},
                {1, 0, 1},
                {0, 1, 0}
        };

        ClearRow result = MatrixOperations.checkRemoving(matrix);

        assertEquals(0, result.getLinesRemoved());
        assertEquals(0, result.getScoreBonus());
        assertTrue(result.getClearedRowIndices().isEmpty());
    }

    @Test
    @DisplayName("Test deepCopyList - should create independent copies")
    void testDeepCopyList() {
        int[][] matrix1 = {{1, 2}, {3, 4}};
        int[][] matrix2 = {{5, 6}, {7, 8}};
        java.util.List<int[][]> original = java.util.List.of(matrix1, matrix2);

        java.util.List<int[][]> copy = MatrixOperations.deepCopyList(original);

        assertEquals(2, copy.size());
        assertArrayEquals(matrix1[0], copy.get(0)[0]);

        // Modify copy and verify original unchanged
        copy.get(0)[0][0] = 99;
        assertEquals(1, original.get(0)[0][0]);
        assertEquals(99, copy.get(0)[0][0]);
    }

    @Test
    @DisplayName("Test intersect with empty brick")
    void testIntersectWithEmptyBrick() {
        int[][] matrix = {
                {0, 0, 0},
                {0, 0, 0}
        };
        int[][] emptyBrick = {
                {0, 0},
                {0, 0}
        };

        // Empty brick should not intersect
        assertFalse(MatrixOperations.intersect(matrix, emptyBrick, 0, 0));
    }

    @Test
    @DisplayName("Test merge with offset position")
    void testMergeWithOffset() {
        int[][] matrix = {
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        int[][] brick = {
                {1, 1, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        int[][] result = MatrixOperations.merge(matrix, brick, 2, 1);

        assertEquals(1, result[1][2]);
        assertEquals(1, result[1][3]);
        assertEquals(0, result[0][0]);
    }

    @Test
    @DisplayName("Test checkRemoving preserves non-full rows")
    void testCheckRemovingPreservesNonFullRows() {
        int[][] matrix = {
                {1, 1, 1},
                {1, 0, 1},
                {1, 1, 1}
        };

        ClearRow result = MatrixOperations.checkRemoving(matrix);

        assertEquals(2, result.getLinesRemoved());
        int[][] newMatrix = result.getNewMatrix();

        // Middle row should still exist at bottom
        boolean foundMiddleRow = false;
        for (int i = 0; i < newMatrix.length; i++) {
            if (newMatrix[i][0] == 1 && newMatrix[i][1] == 0 && newMatrix[i][2] == 1) {
                foundMiddleRow = true;
                break;
            }
        }
        assertTrue(foundMiddleRow, "Non-full row should be preserved");
    }

    @Test
    @DisplayName("Test copy with empty matrix")
    void testCopyEmptyMatrix() {
        int[][] emptyMatrix = {};
        int[][] copy = MatrixOperations.copy(emptyMatrix);

        assertNotNull(copy);
        assertEquals(0, copy.length);
    }

    @Test
    @DisplayName("Test merge with T-shaped brick")
    void testMergeWithTShapedBrick() {
        int[][] matrix = new int[4][4];
        // T-shaped brick (4x4 square matrix)
        int[][] tBrick = {
                {0, 1, 0, 0},
                {1, 1, 1, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        int[][] result = MatrixOperations.merge(matrix, tBrick, 1, 1);

        assertEquals(1, result[1][2]);
        assertEquals(1, result[2][1]);
        assertEquals(1, result[2][2]);
        assertEquals(1, result[2][3]);
    }

    @Test
    @DisplayName("Test intersect at exact boundary")
    void testIntersectAtBoundary() {
        int[][] matrix = {
                {0, 0, 0},
                {0, 0, 0}
        };
        int[][] brick = {
                {1}
        };

        // Should not intersect at valid boundary
        assertFalse(MatrixOperations.intersect(matrix, brick, 0, 0));
        assertFalse(MatrixOperations.intersect(matrix, brick, 2, 1));

        // Should intersect just outside boundary
        assertTrue(MatrixOperations.intersect(matrix, brick, 3, 0));
        assertTrue(MatrixOperations.intersect(matrix, brick, 0, 2));
    }

    @Test
    @DisplayName("Test checkRemoving with all rows full")
    void testCheckRemovingAllRowsFull() {
        int[][] matrix = {
                {1, 1, 1},
                {1, 1, 1},
                {1, 1, 1}
        };

        ClearRow result = MatrixOperations.checkRemoving(matrix);

        assertEquals(3, result.getLinesRemoved());
        assertEquals(450, result.getScoreBonus()); // 50 * 3^2

        // New matrix should be empty
        int[][] newMatrix = result.getNewMatrix();
        for (int i = 0; i < newMatrix.length; i++) {
            for (int j = 0; j < newMatrix[i].length; j++) {
                assertEquals(0, newMatrix[i][j]);
            }
        }
    }

    @Test
    @DisplayName("Test deepCopyList with empty list")
    void testDeepCopyListEmpty() {
        java.util.List<int[][]> emptyList = java.util.List.of();
        java.util.List<int[][]> copy = MatrixOperations.deepCopyList(emptyList);

        assertNotNull(copy);
        assertEquals(0, copy.size());
    }
}
