package com.example.demo1.ZLogicalProgram;

import java.math.BigInteger;
import java.util.Scanner;
import java.util.stream.Stream;

//FibonacciSeries
public class Test510 {

	private static Scanner sc;
	
	public static void printFibonacciSeries(int count) {
/*
		if(count > 0) {
			
			int f1 =0, f2 =1, f3;
			System.out.print(f1 +" , "+f2);
			
			for(int i=2; i<count; i++) {
				f3 = f1 + f2 ;
				System.out.print(" , "+f3);
				
				f1 = f2; f2 = f3;
			}
		}
		else {
			System.out.println("Plz give count greater than 0");
		}	*/
		
/*		Stream.iterate(new long[] {0,1}, p -> new long[] {p[1], p[0]+p[1]}).
			limit(count).forEach(p-> System.out.println(p[0]));	*/
		
		Stream.iterate(new BigInteger[] { BigInteger.ZERO, BigInteger.ONE },
	               p -> new BigInteger[] { p[1], p[0].add(p[1]) }).limit(count)
	      .forEach(p -> System.out.println(p[0]));
	}
	
	public static void main(String[] args) {
	
		sc = new Scanner(System.in);
		
		System.out.println("Please enter counter....");
		
		printFibonacciSeries(sc.nextInt());
	}
}