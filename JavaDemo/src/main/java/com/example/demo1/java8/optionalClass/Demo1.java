package com.example.demo1.java8.optionalClass;

import java.util.Optional;

public class Demo1 {

	public static void main(String[] args) {
		
//		String name = "Khan";
		String name = null;
		
		Optional<String> output = Optional.ofNullable(name);
		
		System.out.println(output);
		
		if(output.isPresent()) 
			System.out.println("In if : "+output.get());
		else 
			System.out.println("In else : No value present.");
	}
}