package com.leetcode.category.sweepline;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;
import java.util.TreeMap;

/**
 * Problem: 218. The Skyline Problem
 * URL: https://leetcode.com/problems/the-skyline-problem/
 * Difficulty: Hard
 * Pattern: Sweep Line / Heap
 */
public class TheSkylineProblem {
    public List<List<Integer>> getSkyline(int[][] buildings) {
        List<int[]> list = new ArrayList<>();
        for (int[] b : buildings) {
            list.add(new int[]{b[0], -b[2]});
            list.add(new int[]{b[1], b[2]});
        }

        Collections.sort(list, (a, b) -> {
            if (a[0] != b[0]) {
                return Integer.compare(a[0], b[0]);
            }

            return Integer.compare(a[1], b[1]);
        });
        
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        pq.offer(0);

        int prevMax = 0;
        List<List<Integer>> res = new ArrayList<>();
        for(int[] p : list) {
            int x = p[0];
            int h = p[1];

            if (h < 0) {
                pq.offer(-h);
            } else {
                pq.remove(h);
            }

            int currMax = pq.peek();
            if (currMax != prevMax) {
                res.add(Arrays.asList(x, currMax));
                prevMax = currMax;
            }
        }

        return res;
    }

    public List<List<Integer>> v2(int[][] buildings) {
    List<int[]> events = new ArrayList<>();
    for (int[] b : buildings) {
        events.add(new int[]{b[0], -b[2]}); // Start
        events.add(new int[]{b[1], b[2]});  // End
    }

    // Sort events safely [cite: 15, 31]
    Collections.sort(events, (a, b) -> {
        if (a[0] != b[0]) return Integer.compare(a[0], b[0]);
        return Integer.compare(a[1], b[1]);
    });

    List<List<Integer>> result = new ArrayList<>();
    // TreeMap to track height -> count
    TreeMap<Integer, Integer> heights = new TreeMap<>();
    heights.put(0, 1); // The ground
    int prevMax = 0;

    for (int[] e : events) {
        int x = e[0];
        int h = Math.abs(e[1]);

        if (e[1] < 0) { // Start: add height
            heights.put(h, heights.getOrDefault(h, 0) + 1);
        } else { // End: remove or decrement height
            int count = heights.get(h);
            if (count == 1) heights.remove(h);
            else heights.put(h, count - 1);
        }

        int currMax = heights.lastKey(); // O(log N) or O(1)
        if (currMax != prevMax) {
            result.add(Arrays.asList(x, currMax));
            prevMax = currMax;
        }
    }
    return result;
}
}