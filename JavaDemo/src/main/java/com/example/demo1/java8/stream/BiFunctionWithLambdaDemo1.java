package com.example.demo1.java8.stream;

import java.util.function.BiFunction;

public class BiFunctionWithLambdaDemo1 implements BiFunction<Integer, Integer, Integer> {

	@Override
	public Integer apply(Integer i, Integer j) {
		return (i+j);
	}
	
	public static void main(String[] args) {
		BiFunction<Integer, Integer, Integer> bfd1 = new BiFunctionWithLambdaDemo1();
		System.out.println(bfd1.apply(23, 35));
	}
}