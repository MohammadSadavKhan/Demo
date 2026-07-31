package com.example.demo1.ZLogicalProgram;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Test105 {

	public static void main(String[] args) {
		
		List<Integer> list = Arrays.asList(3,6,8,4,45,68);
		
		Optional<Integer> firstElement = list.stream().findFirst();
		
		if(firstElement.isPresent())
			System.out.println(firstElement.get());
		else
			System.out.println("List is empty.....");
		
		Optional<Integer> anyElement = list.stream().findAny();
		
		if(anyElement.isPresent())
			System.out.println(anyElement.get());
		else
			System.out.println("List is empty.....");
	}
}