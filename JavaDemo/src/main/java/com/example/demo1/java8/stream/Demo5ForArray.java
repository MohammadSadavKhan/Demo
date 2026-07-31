package com.example.demo1.java8.stream;

import java.util.Arrays;
import java.util.stream.Stream;

public class Demo5ForArray {

	public static void main(String[] args) {
		
		String[] arr = {"Sadav", "Shubham", "Ankit", "Rahul"};
		
		Stream<String> s = Arrays.stream(arr);
		
		s.forEach(System.out::println);
	}
}