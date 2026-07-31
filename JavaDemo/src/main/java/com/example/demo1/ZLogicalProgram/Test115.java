package com.example.demo1.ZLogicalProgram;

import java.util.function.Function;
import java.util.stream.Collectors;

//Find Duplicate Characters
public class Test115 {

	public static void main(String[] args) {
		
		String str = "Mohammad Sadav Khan";
		
		str.chars().mapToObj(c -> (char) c).filter(c -> c != ' ')
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
				.entrySet().stream().filter(m -> m.getValue() > 1)
				.forEach(e -> System.out.println(e.getKey() +" : "+e.getValue()));
	}
}
