package com.example.demo1.ZLogicalProgram;

import java.util.stream.IntStream;

//Factorial
public class Test513 {

	public static void main(String[] args) {
		
		int n=5; long fact =1;
		
//		for (int i = 1; i <= n; i++) {
//            fact *= i;
//        }
		
		fact = IntStream.rangeClosed(1, n).reduce(1, (a,b) -> a*b);

        System.out.println("Factorial of " + n + " is " + fact);
	}
}