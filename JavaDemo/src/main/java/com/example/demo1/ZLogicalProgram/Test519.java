package com.example.demo1.ZLogicalProgram;

//EqualChar
public class Test519 {

	public static void main(String[] args) {
		
		String s1 = "Sadav";
		String s2 = new String("Sadav");
		
		String s3 = s1;
		String s4 = s2;
		
		System.out.println(s1 == s2);
		System.out.println(s1.equals(s2));

		System.out.println(s3 == s4);
		System.out.println(s3.equals(s4));
	}
}