package com.example.demo1.java8.stream;

import java.util.function.BiFunction;

public class BiFunctionWithLambdaDemo3 {
	
	public static void main(String[] args) {
		BiFunction<Integer, Integer, Integer> bfd3 = (i, j) -> i+j;

		System.out.println(bfd3.apply(223, 443));
	}
}