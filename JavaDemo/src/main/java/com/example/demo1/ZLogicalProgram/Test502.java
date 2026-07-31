package com.example.demo1.ZLogicalProgram;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Test502 {

	public static void main(String[] args) {
		
		List<String> list = Arrays.asList("Hi", "", "Hello", "Fine", "", "", "Thank you",
				"Hi", "", "Hello", "Fine", "Always Welcome", "", "Thank you");

		List<String> emptyList = list.stream().filter(s -> s.isEmpty()).collect(Collectors.toList());
		
		System.out.println(emptyList.size());

		List<String> countChatList = list.stream().filter(s -> s.length() > 3).collect(Collectors.toList());
		
		System.out.println(countChatList);
	}
}