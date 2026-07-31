package com.example.demo1.ZLogicalProgram;

import java.util.stream.IntStream;

//Palindrome Number (same forwards and backwards).
public class Test509 {

	public static void main(String[] args) {

		int num = 313, reversed = 0, original = num;
		
		while(num > 0) {
			reversed = reversed * 10 + num % 10;
			num = num / 10;
		}
		
		if(original == reversed)
			 System.out.println(original + " is a palindrome.");
		else
			 System.out.println(original + " is not a palindrome."); 
		
		System.out.println("===========================With Stream API===========================");
		
		if (isPalindrome(original)) {
            System.out.println(original + " is a palindrome.");
        } else {
            System.out.println(original + " is not a palindrome.");
        }
	}

	private static boolean isPalindrome(int number) {
		
		String str = String.valueOf(number);
		
		return IntStream.range(0, str.length() / 2)
				.allMatch(i -> str.charAt(i) == str.charAt(str.length() - i - 1));
	}
}