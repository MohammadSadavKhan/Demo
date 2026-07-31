package com.example.demo1.ZLogicalProgram;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Test524 {

	public static void main(String[] args) {
		
		List<Integer> list = Arrays.asList(1121, 456, 1235, 9, 214, 198, 1209);
		
		List<Integer> result = list.stream().filter(n -> String.valueOf(n)
									.startsWith("1")).collect(Collectors.toList());
		
		System.out.println(result);
	}
}