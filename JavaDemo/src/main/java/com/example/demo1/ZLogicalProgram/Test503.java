package com.example.demo1.ZLogicalProgram;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//CountStringStartWithAnyChar
public class Test503 {

	public static void main(String[] args) {
		
		String[] arr = {"Hi", "", "Hello", "Fine", "Always Welcome", "", "Thank you"};
		
		List<String> list = Arrays.stream(arr).filter(c -> c.startsWith("H")).collect(Collectors.toList());
		
		System.out.println(list);
	}
}