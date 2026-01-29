package com.leetcode.category.sweepline;

import com.leetcode.common.Interval;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

/**
 * Problem: 759. Employee Free Time
 * URL: https://leetcode.com/problems/employee-free-time/
 * Difficulty: Hard
 * Pattern: Sweep Line / Heap
 */
public class EmployeeFreeTime {
    public List<Interval> employeeFreeTime(List<List<Interval>> schedule) {

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> {
            if (a[0] != b[0]) {
                return Integer.compare(a[0], b[0]);
            }

            return Integer.compare(a[1], b[1]);
        });

        for (List<Interval> intervals : schedule) {
            for (Interval itv : intervals) {
                pq.offer(new int[]{itv.start, 1});
                pq.offer(new int[]{itv.end, -1});
            }
        }

        List<Interval> res = new ArrayList<>();

        int balance = 0;
        int prev = -1;
        while(!pq.isEmpty()){
            int[] event = pq.poll();

            if (event[1] > 0) {
                if (balance == 0 && prev != -1 && prev < event[0]) {
                    res.add(new Interval(prev, event[0]));
                }
            }
            balance += event[1];

            if (balance == 0) {
                prev = event[0];
            } 
        }

        return res;
    }

    public List<Interval> v2(List<List<Interval>> schedule) {
        List<Interval> events = new ArrayList<>();
        for (List<Interval> l :schedule) {
            events.addAll(l);
        }

        events.sort((a, b) -> Integer.compare(a.start, b.start));

        List<Interval> res = new ArrayList<>();
        int prevEnd = events.get(0).end;
        for (Interval curr : events) {
            if (curr.start > prevEnd) {
                res.add(new Interval(prevEnd, curr.start));
            }

            prevEnd = Math.max(curr.end, prevEnd);
        }

        return res;
    }


    // optimized -> similar to merge k sorted list
    public List<Interval> v3(List<List<Interval>> schedule) {

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));

        for (int i = 0; i < schedule.size(); ++i) {
            pq.offer(new int[]{schedule.get(i).get(0).start, i, 0});
        }

        List<Interval> res = new ArrayList<>();
        int prevEnd = pq.peek()[0];
        while(!pq.isEmpty()) {
            int[] top = pq.poll();
            int employee = top[1];
            int index = top[2];

            Interval curr = schedule.get(employee).get(index);

            if (curr.start > prevEnd) {
                res.add(new Interval(prevEnd, curr.start));
            }

            prevEnd = Math.max(curr.end, prevEnd);

            if (schedule.get(employee).size() - 1 > index) {
                pq.offer(new int[]{schedule.get(employee).get(index + 1).start, employee, index + 1});
            }
        }

        return res;

    }
    
}