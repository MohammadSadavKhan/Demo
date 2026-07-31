package com.example.demo1.java8.methodReference;

import java.util.function.BiFunction;

public class Demo2 {
	
	public static int add(int i, int j) {
		return i+j;
	}

	public static void main(String[] args) {
		
		//method reference for static method
		//lamda expression
		BiFunction<Integer, Integer, Integer> biFunction = (i,j) -> Demo2.add(i, j);
		System.out.println(biFunction.apply(4,5));
		
		//with MF
		BiFunction<Integer, Integer, Integer> biFunctionMf = Demo2::add;
		System.out.println(biFunctionMf.apply(6,9));
	}
}

