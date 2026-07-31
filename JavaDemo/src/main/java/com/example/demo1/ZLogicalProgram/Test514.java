package com.example.demo1.ZLogicalProgram;

//Reverse string using recursion
public class Test514 {

	public static void main(String[] args) {
		
		String original = "mohammad Sadav Khan";
		
		String reversed = reverseString(original);
		
		System.out.println("Original : "+original);
		System.out.println("Reversed : "+reversed);
	}
	
	public static String reverseString(String str) {
		
		if(str.isEmpty())
			return str;
		else
			return reverseString(str.substring(1)) + str.charAt(0);
		
//		return new StringBuilder(str).reverse().toString();
	}
}