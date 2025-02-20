package com.example.demo1.array;

public class Demo1CopyArray {

	public static void main(String[] args) {
		
		String[] arr = {"Sadav", "Shubham", "Vivek", "Jay", "Anand", "Amit", "Rahul"};
		
		String[] copyArr = new String[4];
		
		System.arraycopy(arr, 0, copyArr, 1, 2);
		
		for(String s : copyArr) System.out.println(s);
	}
}