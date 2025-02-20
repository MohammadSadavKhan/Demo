package com.example.demo1.array;

import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.Collectors;

public class ReverseArray {

	public static void main(String[] args) {
		
		Integer[] arr = {3,4,56,7,8,9};
		
		Arrays.stream(arr).sorted(Comparator.reverseOrder()).collect(Collectors.toList()).
			forEach(s -> System.out.println(s)); 
		
/*		int[] ra = new int[arr.length];
		
		int ral = arr.length-1;
		
		for(int i=0; i< arr.length; i++) {
			ra[i] = arr[ral-i];
		}
		
		for(int i=0; i< ra.length; i++) {
			System.out.println(ra[i]);
		}  */
	}
}