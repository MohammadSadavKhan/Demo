package com.example.demo1.java8.lambda;

interface Addable {
	public int add(int i, int j);
}

public class LambdaWithParameters {

	public static void main(String[] args) {
		
		Addable a1 = (a,b) -> a+b;
		int result = a1.add(4, 5);
		
		System.out.println("Result 1 : "+ result);
		
		Addable a2 = (a,b) -> {
			return (a+b);
		};
		
		System.out.println("Result 2 : "+ a2.add(23, 32));
	}
}