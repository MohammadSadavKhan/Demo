package com.example.demo1.ZLogicalProgram;

import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.List;

//Java 8 Statistics Example: Get count, min, max, sum, and the average for numbers
public class Test506 {

	public static void main(String[] args) {
		
		List<Integer> list =  Arrays.asList(3,5,7,8,9,5,24,76);
		
		IntSummaryStatistics statistics = list.stream().mapToInt(x -> x).summaryStatistics();
		
		System.out.println("Min Num : "+statistics.getMin());
		System.out.println("Max Num : "+statistics.getMax());
		System.out.println("Sum : "+statistics.getSum());
		System.out.println("Average : "+statistics.getAverage());
		System.out.println("Count : "+statistics.getCount());
	}
}