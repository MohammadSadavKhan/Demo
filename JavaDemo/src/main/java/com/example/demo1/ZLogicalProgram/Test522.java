package com.example.demo1.ZLogicalProgram;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

//Find the list of integer whose number ends with zero. I/P : [45,4,2,56,8,90,30], O/P : [90, 30]
public class Test522 {

	public static void main(String[] args) {
		
		List<Integer> list = Arrays.asList(45,4,2,56,8,90,30);
		
		List<Integer> l = list.stream().filter(a -> a%10 == 0).collect(Collectors.toList());

		System.out.println(l);
		
		List<Integer> l1 = new Random().ints(22,45,56).boxed().sorted().collect(Collectors.toList());
		
		System.out.println(l1);
	}
}