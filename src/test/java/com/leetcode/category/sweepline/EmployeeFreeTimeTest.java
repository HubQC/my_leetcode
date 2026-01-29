package com.leetcode.category.sweepline;

import com.leetcode.common.Interval;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class EmployeeFreeTimeTest {
    
    private final EmployeeFreeTime solution = new EmployeeFreeTime();

    @Test
    public void testExample1() {
        // schedule = [[[1,2],[5,6]],[[1,3]],[[4,10]]]
        List<List<Interval>> schedule = new ArrayList<>();
        schedule.add(Arrays.asList(new Interval(1, 2), new Interval(5, 6)));
        schedule.add(Arrays.asList(new Interval(1, 3)));
        schedule.add(Arrays.asList(new Interval(4, 10)));
        
        // Output: [[3,4]]
        List<Interval> expected = Arrays.asList(new Interval(3, 4));
        assertEquals(expected, solution.employeeFreeTime(schedule));
    }

    @Test
    public void testExample2() {
        // schedule = [[[1,3],[6,7]],[[2,4]],[[2,5],[9,12]]]
        List<List<Interval>> schedule = new ArrayList<>();
        schedule.add(Arrays.asList(new Interval(1, 3), new Interval(6, 7)));
        schedule.add(Arrays.asList(new Interval(2, 4)));
        schedule.add(Arrays.asList(new Interval(2, 5), new Interval(9, 12)));
        
        // Output: [[5,6], [7,9]]
        List<Interval> expected = Arrays.asList(new Interval(5, 6), new Interval(7, 9));
        assertEquals(expected, solution.employeeFreeTime(schedule));
    }
}
