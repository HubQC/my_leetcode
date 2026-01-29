package com.leetcode.category.sweepline;

import java.util.PriorityQueue;

/**
 * Problem: 1094. Car Pooling
 * URL: https://leetcode.com/problems/car-pooling/
 * Difficulty: Medium
 * Pattern: Sweep Line / Bucket Sort
 */
public class CarPooling {
    // trips[i] = [numPassengersi, fromi, toi]
    public boolean carPooling(int[][] trips, int capacity) {
        // TODO: Implement this method

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> {
            if (a[0] != b[0]) {
                return Integer.compare(a[0], b[0]);
            }

            return Integer.compare(a[1], b[1]);
        });

        for (int[] trip : trips) {
            int psg = trip[0];
            int onboard = trip[1];
            int offboard = trip[2];
            pq.offer(new int[]{onboard, psg});
            pq.offer(new int[]{offboard, -psg});
        }

        int required = 0;
        while(!pq.isEmpty()) {
            required += pq.poll()[1];

            if (required > capacity) {
                return false;
            } 
        }

        return true;
    }

    // trips[i] = [numPassengersi, fromi, toi]
    private boolean v2(int[][] trips, int capacity) {
        int[] stops = new int[1001];

        for (int[] trip : trips) {
            int on = trip[1];
            int off = trip[2];
            int psg = trip[0];

            stops[on] += psg;
            stops[off] -= psg;
        }

        int required = 0;
        for (int i = 0; i < stops.length; ++i) {
            required += stops[i];
            if (required > capacity) {
                return false;
            }
        }

        return true;
    }
}