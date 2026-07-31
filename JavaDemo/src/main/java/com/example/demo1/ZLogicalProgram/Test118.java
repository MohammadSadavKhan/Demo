package com.example.demo1.ZLogicalProgram;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

//Find Highest Frequency Character
public class Test118 {
	
	public static void main(String[] args) {

        String str = "programming";

        Map.Entry<Character, Long> result = str.chars().mapToObj(c -> (char)c)
               				.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
               					.entrySet().stream()
               						.max(Map.Entry.comparingByValue()).get();

        System.out.println(result.getKey() + " = " + result.getValue());
    }

}