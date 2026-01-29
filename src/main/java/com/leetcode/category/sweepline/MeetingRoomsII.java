package com.leetcode.category.sweepline;

import java.util.Arrays;
import java.util.PriorityQueue;

/**
 * Problem: 253. Meeting Rooms II
 * URL: https://leetcode.com/problems/meeting-rooms-ii/
 * Difficulty: Medium
 * Pattern: Sweep Line / Heap / Sort
 */
public class MeetingRoomsII {
    public int minMeetingRooms(int[][] intervals) {
        if (internvals == null || intervals.length == 0 || intervals[0].length == 0) {
            return 0;
        }

        PriorityQueue<int[]> q = new PriorityQueue<>((a, b) -> {
            if (a[0] != b[0]) {
                return Integer.compare(a[0], b[0]);
            }

            return Integer.compare(a[1], b[1]);
        });

        for (int[] itv : intervals) {
            q.offer(new int[]{itv[0], 1});
            q.offer(new int[]{itv[1], -1});
        }

        int maxRoom = 0;
        int currRoom = 0;

        while(!q.isEmpty()) {
            currRoom += q.poll()[1];
            maxRoom = Math.max(currRoom, maxRoom);
        }

        return maxRoom;
    }

    private int v2(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        PriorityQueue<int[]> rooms = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));

        for (int[] itv : intervals) {
            if (rooms.isEmpty()) {
                rooms.offer(itv);
            } else {
                if (itv[0] >= rooms.peek()[1]) {
                    rooms.poll();
                }
                rooms.offer(itv);
            }
        }

        return rooms.size();
    }
}