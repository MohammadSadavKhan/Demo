package com.example.demo1.exception.custom;

import java.util.Scanner;

class InvalidAgeException extends RuntimeException {
	
	public InvalidAgeException(String mes) {
		super(mes);
	}
}

public class InvalidAge {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter age.");
		
		int age = sc.nextInt();
		
		if(age < 18 || age > 150) {
			throw new InvalidAgeException("You have entered "+ age +", please enter valid age between 18 to 150.");
		}
//		else {
			System.out.println("Valid age is :"+age);
//		}
	}
}
