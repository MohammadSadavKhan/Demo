package com.example.demo1.java8.stream;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

public class Demo4ForSet {

	public static void main(String[] args) {
		
		List<String> c = Arrays.asList("Java", "MySQL", "Angular", "CSS");
		
		Set<String> set = new HashSet<>(c);
		
		Stream<String> s = set.stream();
		
		s.forEach(System.out::println);
	}
}