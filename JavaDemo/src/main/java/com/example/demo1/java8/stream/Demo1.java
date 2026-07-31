package com.example.demo1.java8.stream;

import java.util.stream.Stream;

//create stream
public class Demo1 {

	public static void main(String[] args) {
		
		Stream<String> s = Stream.of("a","b","d","c");
		
		s.forEach(System.out::println);
	}
}