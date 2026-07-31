package com.example.demo1.ZLogicalProgram;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Test505 {

	public static void main(String[] args) {
		
		Integer[] arr = {3,5,7,8,9,5,24,76};
		
		List<Integer> squareListWithNumbers =  Arrays.stream(arr).map(x -> x*x).
				collect(Collectors.toList());
		System.out.println(squareListWithNumbers);
		
		List<Integer> squareListWithDistinctNumbers = Arrays.stream(arr).distinct()
				.map(x -> x*x).collect(Collectors.toList());
		
		System.out.println(squareListWithDistinctNumbers);
		
		List<String> list = Arrays.asList("Red", "grEEn", "white", "Orange", "pink");
		
		List<String> result = list.stream().map(s -> s.toUpperCase()).collect(Collectors.toList());
		
		System.out.println(result);
	}
}