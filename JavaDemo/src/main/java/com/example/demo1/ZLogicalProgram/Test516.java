package com.example.demo1.ZLogicalProgram;

//SwapNumbers
public class Test516 {

	public static void main(String[] args) {
		
		int a=10, b= 20;
		
		System.out.println("Before Swap - A : "+ a +" , B :"+b);
		
		a = a + b;
		
		b = a - b;
				
		a = a - b;		
		
		System.out.println("After Swap - A : "+ a +" , B :"+b);
	}
}