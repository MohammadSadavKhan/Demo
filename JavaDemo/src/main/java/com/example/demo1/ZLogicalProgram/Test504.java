package com.example.demo1.ZLogicalProgram;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Test504 {

	public static void main(String[] args) {
		
		String[] arr = {"Hi", "", "Hello", "Fine", "Always Welcome", "", "Thank you"};
		
		List<String> list1 = Arrays.stream(arr).filter(c -> c.length() > 0).collect(Collectors.toList());
		
		System.out.println(list1);

		List<String> list2 = Arrays.stream(arr).filter(c -> c.length() > 2).collect(Collectors.toList());
		
		System.out.println(list2);
		
		List<String> listForUpperCase = Arrays.stream(arr).filter(c -> c.length() > 0).
				map(c -> c.toUpperCase()).collect(Collectors.toList());
		
		System.out.println(listForUpperCase);
	}
}