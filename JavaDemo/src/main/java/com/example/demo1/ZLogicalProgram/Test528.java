package com.example.demo1.ZLogicalProgram;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

//String[] str1 = {"Apple", "Orange", "Mango", "Pear", "Grape", "Guava"};
//String[] str2 = {"Pineapple", "John", "Guava", "Tomato",  "Pear"};
//o/p  = {"Pear", guave}

public class Test528 {

	public static void main(String[] args) {
		
		String[] str1 = {"Apple", "Orange", "Mango", "Pear", "Grape", "Guava"};
		String[] str2 = {"Pineapple", "John", "Guava", "Tomato",  "Pear"};
		
		List<String> list = Stream.concat(Arrays.asList(str1).stream(), Arrays.asList(str2).stream()).
				collect(Collectors.groupingBy(e -> e, Collectors.counting())).
				entrySet().stream().filter(v -> v.getValue() > 1).
				map(Map.Entry :: getKey).collect(Collectors.toList());
		
		System.out.println(list);
	}
}