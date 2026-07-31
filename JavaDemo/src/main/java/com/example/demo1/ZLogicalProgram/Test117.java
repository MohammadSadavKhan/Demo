package com.example.demo1.ZLogicalProgram;

import java.util.stream.Collectors;

//Sort Characters in String
public class Test117 {

	public static void main(String[] args) {
		
		String str = "dcab";
		
		String sort = str.chars().sorted()
						.mapToObj(c -> String.valueOf((char)c))
						.collect(Collectors.joining());
						
		System.out.println(sort);				
	}
}