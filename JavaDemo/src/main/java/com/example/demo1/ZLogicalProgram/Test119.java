package com.example.demo1.ZLogicalProgram;

import java.util.Arrays;
import java.util.List;

public class Test119 {
	
	String color = "red";
	
	private void printColor(String color) {
		color = "purple";
		System.out.println(color);
	}

	public static void main(String[] args) {
		
		List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8);
		
		list.parallelStream()
				.peek(System.out::print)
					.forEachOrdered(System.out::print);
		
		System.out.println();
		
		new Test119().printColor("Blue");
	}
}