package com.example.demo1.java8.stream;

import java.util.Arrays;
import java.util.Collection;
import java.util.stream.Stream;

public class Demo2 {

	public static void main(String[] args) {
		
		Collection<String> c = Arrays.asList("Java", "MySQL", "Angular", "CSS");
		
		Stream<String> s = c.stream();
		
		s.forEach(System.out::println);
	}
}