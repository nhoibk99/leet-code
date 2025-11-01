package com.example.problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Problem_435 {
    public int eraseOverlapIntervals(int[][] intervals) {
        if (intervals.length == 0) return 0;

        // Step 1: sort by end time
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));
        System.out.println(Arrays.deepToString(intervals));
        int count = 0;             // intervals to remove
        int prevEnd = intervals[0][1];  // end of previous interval

        // Step 2: iterate through intervals
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] < prevEnd) {
                // overlap → remove this one
                count++;
            } else {
                // no overlap → keep and update end
                prevEnd = intervals[i][1];
            }
        }
        return count;
    }

    public int eraseOverlapIntervals1(int[][] intervals) {
        //sort by start time
        Arrays.sort(intervals, (a, b) -> {
            if (a[0] == b[0]) return Integer.compare(a[1], b[1]);
            return Integer.compare(a[0], b[0]);
        });
        System.out.println(Arrays.deepToString(intervals));
        List<int[]> list = Arrays.asList(intervals);
        for (int i = 0; i < list.size() - 2; i++) {
            for (int j = i + 1; j < list.size(); j++) {
                if(list.get(i)[0] <= list.get(j)[0] && list.get(i)[1] >= list.get(j)[1]){
                    list.remove(i);
                    break;
                }
            }
        }
        System.out.println(list);
        int count = 0;
        for (int i = 1; i < intervals.length; i++) {
            if ((intervals[i][0] == intervals[i - 1][0])
                    || intervals[i][0] < intervals[i - 1][1]) {
                count++;
                intervals[i] = intervals[i - 1];
            }
        }
        System.out.println(Arrays.deepToString(intervals));
        return count;
    }

}
