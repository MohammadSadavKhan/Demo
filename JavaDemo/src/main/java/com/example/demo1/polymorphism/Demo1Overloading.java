package com.example.demo1.polymorphism;


public class Demo1Overloading {

	public static int add(int i, int j) {
		return i+j;
	}
	
	public static int add(int i, int j, int k) {
		return i+j+k;
	}
	
	public static void main(String[] args) {
		 
		System.out.println(Demo1Overloading.add(23, 45));
		System.out.println(Demo1Overloading.add(45, 15, 65));
	}
}