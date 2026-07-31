package com.example.demo1.ZLogicalProgram;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/*As I said, the Stream.peek() method is very useful for debugging and 
understating the stream-related code in Java. Here is a couple of 
more example of using peek() to understand how bulk data operations 
are processed by Stream utility. */

public class Test507 {

	public static void main(String[] args) {
		
		List<String> list = Arrays.asList("MSK", "Shubham", "Sumit", 
				"Priya", "Raj", "Rahul", "Mohan");
		
		List<String> list2 =list.stream().filter(s -> s.length() > 4)
				.peek(e -> System.out.println("After first filter : "+e))
					.filter(s -> s.startsWith("S")).peek(e -> System.out.println("After second filter : "+e))
					.map(x -> x.toLowerCase()).peek(e -> System.out.println("Name in lowercase : "+e))
				.collect(Collectors.toList());
			
		System.out.println("List2 :"+list2);
	}
}