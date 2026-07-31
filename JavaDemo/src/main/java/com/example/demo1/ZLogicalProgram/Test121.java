package com.example.demo1.ZLogicalProgram;

import java.util.Arrays;

/*
	Given an array of N intervals in the form of (start[i], end[i]), 
	where start[i] is the starting point of the interval and end[i] is the 
	ending point of the interval, return the minimum number of intervals 
	that need to be removed to make the remaining intervals non-overlapping. . 
	Input: Intervals = [ [1, 2], [2, 3], [3, 4], [1, 3] ] 
	Output: 1 
	
	Input: Intervals = [ [1, 3], [1, 4], [3, 5], [3, 4], [4, 5] ] 
	Output: 2 */
public class Test121 {

	public static int eraseOverlapIntervals(int[][] intervals) {
        if (intervals.length == 0) return 0;

        // Step 1: Sort by end time
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));

        int count = 0;
        int lastEnd = intervals[0][1];

        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] < lastEnd) {
                // Overlap → remove
                count++;
            } else {
                // No overlap → update lastEnd
                lastEnd = intervals[i][1];
            }
        }

        return count;
    }
 
	public static void main(String[] args) {
        int[][] intervals1 = {{1,2},{2,3},{3,4},{1,3}};
        System.out.println(eraseOverlapIntervals(intervals1)); // Output: 1

        int[][] intervals2 = {{1,3},{1,4},{3,5},{3,4},{4,5}};
        System.out.println(eraseOverlapIntervals(intervals2)); // Output: 2
    }
}