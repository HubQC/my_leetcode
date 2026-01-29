package com.leetcode.category.sweepline;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TheSkylineProblemTest {
    
    private final TheSkylineProblem solution = new TheSkylineProblem();

    @Test
    public void testExample1() {
        int[][] buildings = {
            {2, 9, 10}, {3, 7, 15}, {5, 12, 12}, {15, 20, 10}, {19, 24, 8}
        };
        // Expected: [[2, 10], [3, 15], [7, 12], [12, 0], [15, 10], [20, 8], [24, 0]]
        List<List<Integer>> expected = Arrays.asList(
            Arrays.asList(2, 10),
            Arrays.asList(3, 15),
            Arrays.asList(7, 12),
            Arrays.asList(12, 0),
            Arrays.asList(15, 10),
            Arrays.asList(20, 8),
            Arrays.asList(24, 0)
        );
        assertEquals(expected, solution.getSkyline(buildings));
    }

    @Test
    public void testExample2() {
        int[][] buildings = {{0, 2, 3}, {2, 5, 3}};
        // Merged flat skyline: [[0, 3], [5, 0]]
        List<List<Integer>> expected = Arrays.asList(
            Arrays.asList(0, 3),
            Arrays.asList(5, 0)
        );
        assertEquals(expected, solution.getSkyline(buildings));
    }
}
