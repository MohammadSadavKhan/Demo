package com.example.demo1.logicalExm;

public class ReverseStringUsingRecursion {

	public static void main(String[] args) {
        String str = "mohammad sadav khan";
        String reversed = reverseString(str);
        System.out.println(reversed);
    }
	
	 public static String reverseString(String str) {
        if(str.isEmpty()) {
        	return str;
        }
        else {
        	return reverseString(str.substring(1)) + str.charAt(0);
        }
    }
}