package com.example.demo1.ZLogicalProgram;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

//You want to move all 0s to the right side of a list 
//using Java 8, while keeping the order of non-zero elements.
public class Test120 {

	public static void main(String[] args) {
		
		List<Integer> list = Arrays.asList(1, 0, 3, 0, 5, 0, 7);
		
		List<Integer> result = Stream.concat(
								list.stream().filter(l -> l != 0),
									list.stream().filter(l -> l == 0)).
								collect(Collectors.toList());
		
		System.out.println(result);
	}
}