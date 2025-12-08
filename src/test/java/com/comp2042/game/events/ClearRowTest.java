package com.comp2042.game.events;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for ClearRow event class
 */
class ClearRowTest {

    @Test
    @DisplayName("Test ClearRow with lines removed")
    void testClearRowWithLinesRemoved() {
        int[][] newMatrix = {{0, 0}, {0, 0}};
        List<Integer> clearedIndices = Arrays.asList(1, 2);

        ClearRow clearRow = new ClearRow(2, newMatrix, 200, clearedIndices);

        assertEquals(2, clearRow.getLinesRemoved());
        assertEquals(200, clearRow.getScoreBonus());
        assertArrayEquals(newMatrix, clearRow.getNewMatrix());
        assertEquals(clearedIndices, clearRow.getClearedRowIndices());
    }

    @Test
    @DisplayName("Test ClearRow with no lines removed")
    void testClearRowWithNoLinesRemoved() {
        int[][] newMatrix = {{1, 0}, {0, 1}};
        List<Integer> clearedIndices = List.of();

        ClearRow clearRow = new ClearRow(0, newMatrix, 0, clearedIndices);

        assertEquals(0, clearRow.getLinesRemoved());
        assertEquals(0, clearRow.getScoreBonus());
        assertArrayEquals(newMatrix, clearRow.getNewMatrix());
        assertTrue(clearRow.getClearedRowIndices().isEmpty());
    }

    @Test
    @DisplayName("Test ClearRow score bonus calculation")
    void testScoreBonusCalculation() {
        int[][] matrix = {{0}};

        // 1 line: 50 * 1^2 = 50
        ClearRow single = new ClearRow(1, matrix, 50, List.of(0));
        assertEquals(50, single.getScoreBonus());

        // 2 lines: 50 * 2^2 = 200
        ClearRow double_ = new ClearRow(2, matrix, 200, Arrays.asList(0, 1));
        assertEquals(200, double_.getScoreBonus());

        // 3 lines: 50 * 3^2 = 450
        ClearRow triple = new ClearRow(3, matrix, 450, Arrays.asList(0, 1, 2));
        assertEquals(450, triple.getScoreBonus());

        // 4 lines (Tetris): 50 * 4^2 = 800
        ClearRow tetris = new ClearRow(4, matrix, 800, Arrays.asList(0, 1, 2, 3));
        assertEquals(800, tetris.getScoreBonus());
    }

    @Test
    @DisplayName("Test ClearRow with single line")
    void testSingleLineClear() {
        int[][] newMatrix = {{0, 0, 0}};
        List<Integer> clearedIndices = List.of(5);

        ClearRow clearRow = new ClearRow(1, newMatrix, 50, clearedIndices);

        assertEquals(1, clearRow.getLinesRemoved());
        assertEquals(1, clearRow.getClearedRowIndices().size());
        assertEquals(5, clearRow.getClearedRowIndices().get(0));
    }

    @Test
    @DisplayName("Test ClearRow with multiple non-consecutive lines")
    void testMultipleNonConsecutiveLines() {
        int[][] newMatrix = {{0, 0}, {0, 0}, {0, 0}};
        List<Integer> clearedIndices = Arrays.asList(2, 5, 7);

        ClearRow clearRow = new ClearRow(3, newMatrix, 450, clearedIndices);

        assertEquals(3, clearRow.getLinesRemoved());
        assertEquals(3, clearRow.getClearedRowIndices().size());
        assertTrue(clearRow.getClearedRowIndices().contains(2));
        assertTrue(clearRow.getClearedRowIndices().contains(5));
        assertTrue(clearRow.getClearedRowIndices().contains(7));
    }

    @Test
    @DisplayName("Test getClearedRowIndices returns correct list")
    void testGetClearedRowIndices() {
        List<Integer> expectedIndices = Arrays.asList(10, 15, 20);
        int[][] matrix = {{0}};

        ClearRow clearRow = new ClearRow(3, matrix, 450, expectedIndices);

        List<Integer> actualIndices = clearRow.getClearedRowIndices();
        assertEquals(expectedIndices.size(), actualIndices.size());
        assertTrue(actualIndices.containsAll(expectedIndices));
    }

    @Test
    @DisplayName("Test ClearRow matrix is accessible")
    void testNewMatrixAccessible() {
        int[][] newMatrix = {
            {1, 0, 1},
            {0, 1, 0},
            {1, 1, 1}
        };

        ClearRow clearRow = new ClearRow(0, newMatrix, 0, List.of());

        int[][] returnedMatrix = clearRow.getNewMatrix();
        assertNotNull(returnedMatrix);
        assertEquals(3, returnedMatrix.length);
        assertEquals(3, returnedMatrix[0].length);
    }

    @Test
    @DisplayName("Test ClearRow with empty matrix")
    void testEmptyMatrix() {
        int[][] emptyMatrix = {};
        List<Integer> clearedIndices = List.of();

        ClearRow clearRow = new ClearRow(0, emptyMatrix, 0, clearedIndices);

        assertEquals(0, clearRow.getLinesRemoved());
        assertEquals(0, clearRow.getScoreBonus());
        assertNotNull(clearRow.getNewMatrix());
    }

    @Test
    @DisplayName("Test lines removed matches cleared indices size")
    void testLinesRemovedMatchesIndicesSize() {
        int[][] matrix = {{0}};
        List<Integer> indices = Arrays.asList(1, 2, 3, 4, 5);

        ClearRow clearRow = new ClearRow(5, matrix, 1250, indices);

        assertEquals(clearRow.getLinesRemoved(), clearRow.getClearedRowIndices().size());
    }
}
