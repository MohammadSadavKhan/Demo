package com.example.demo1.ZLogicalProgram;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

//Find list palindrome string from given input
public class Test123 {

	public static void main(String[] args) {
		
		 List<String> list = Arrays.asList("apple", "banana", "hiih", "madam", "abcba");
		 
	        List<String> palindromeList = list.stream()
	                .filter(str -> IntStream.range(0, str.length() / 2)
	                        .allMatch(i -> str.charAt(i) == str.charAt(str.length() - 1 - i)))
	                .collect(Collectors.toList());

	        System.out.println(palindromeList); 
	}
}