package com.leetcode.category.sweepline;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CarPoolingTest {
    
    private final CarPooling solution = new CarPooling();

    @Test
    public void testExample1() {
        int[][] trips = {{2, 1, 5}, {3, 3, 7}};
        int capacity = 4;
        // 1-5: +2 passengers
        // 3-7: +3 passengers
        // At 3: 2 + 3 = 5 > 4 -> False
        assertFalse(solution.carPooling(trips, capacity));
    }

    @Test
    public void testExample2() {
        int[][] trips = {{2, 1, 5}, {3, 3, 7}};
        int capacity = 5;
        // Max needed is 5. Capacity is 5. -> True
        assertTrue(solution.carPooling(trips, capacity));
    }

    @Test
    public void testExactCapacity() {
        int[][] trips = {{2, 1, 5}, {2, 5, 8}}; // Drop off at 5, Pick up at 5
        int capacity = 2;
        // Time 1: +2 -> 2. OK.
        // Time 5: -2 (drop), +2 (pick) -> Net 2. OK.
        assertTrue(solution.carPooling(trips, capacity));
    }
}
