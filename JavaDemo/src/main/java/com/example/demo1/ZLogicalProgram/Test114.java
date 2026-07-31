package com.example.demo1.ZLogicalProgram;

import java.util.LinkedHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;

//First Non-Repeated Character
public class Test114 {

	public static void main(String[] args) {
		
		String str = "Mohammad Sadav Khan";
		
		Character result = str.chars().mapToObj(c -> (char) c)
							.collect(Collectors.groupingBy(Function.identity() , 
									LinkedHashMap :: new, Collectors.counting()))
							.entrySet().stream().filter(e -> e.getValue() == 1)
							.findFirst().get().getKey();
		
		System.out.println(result);
	}
}