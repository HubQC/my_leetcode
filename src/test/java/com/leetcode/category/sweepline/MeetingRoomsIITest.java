package com.leetcode.category.sweepline;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MeetingRoomsIITest {
    
    private final MeetingRoomsII solution = new MeetingRoomsII();

    @Test
    public void testExample1() {
        int[][] intervals = {{0, 30}, {5, 10}, {15, 20}};
        assertEquals(2, solution.minMeetingRooms(intervals));
    }

    @Test
    public void testExample2() {
        int[][] intervals = {{7, 10}, {2, 4}};
        assertEquals(1, solution.minMeetingRooms(intervals));
    }

    @Test
    public void testOverlap() {
        int[][] intervals = {{1, 4}, {2, 5}, {3, 6}};
        // 1-4 uses room 1
        // 2-5 needs new room -> room 2
        // 3-6 needs new room -> room 3 (since 1 and 2 are busy at 3)
        // At time 3: Room 1 (busy until 4), Room 2 (busy until 5), Room 3 starts.
        assertEquals(3, solution.minMeetingRooms(intervals));
    }

    @Test
    public void testEmpty() {
        assertEquals(0, solution.minMeetingRooms(new int[][]{}));
    }
}
