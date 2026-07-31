package com.example.demo1.java8.methodReference;

import java.util.function.Function;

public class Demo1 {

	public static void main(String[] args) {
		
		//method reference for static method
		//lamda expression
		Function<Integer, Double> function = (input) -> Math.sqrt(input);
		System.out.println(function.apply(4));
		
		//with MF
		Function<Integer, Double> functionMf = Math::sqrt;
		System.out.println(functionMf.apply(5));
	}
}