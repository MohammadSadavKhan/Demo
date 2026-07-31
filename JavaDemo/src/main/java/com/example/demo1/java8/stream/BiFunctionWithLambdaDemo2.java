package com.example.demo1.java8.stream;

import java.util.function.BiFunction;

public class BiFunctionWithLambdaDemo2 {
	
	public static void main(String[] args) {
		BiFunction<Integer, Integer, Integer> bfd2 = new BiFunction<Integer, Integer, Integer>() {
			public Integer apply(Integer i, Integer j) {
				return i+j;
			}
		};
		
		System.out.println(bfd2.apply(23, 43));
	}
}	