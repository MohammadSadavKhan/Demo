package com.example.demo1.java8.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Demo3ForList {

	public static void main(String[] args) {
		
		List<String> list = Arrays.asList("Java", "MySQL", "Angular", "CSS");
		
		Stream<String> s = list.stream();
		
		s.forEach(System.out::println);
	}
}