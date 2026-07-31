package com.example.demo1.java8.optionalClass;

import java.util.Optional;

public class Demo2 {

	public static void main(String[] args) {
		
		String email = "khan@gmail.com";
//		String email = null;
		
		Optional<Object> emptyObject = Optional.empty();
		
		System.out.println(emptyObject);
		
		Optional<String> stringOf = Optional.of(email);
		System.out.println(stringOf);
		
		String name = "Khan";
		
		Optional<String> output = Optional.ofNullable(name);
		
		System.out.println(output);
	}
}