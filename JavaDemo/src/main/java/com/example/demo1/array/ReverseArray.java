package com.example.demo1.array;

import java.util.Arrays;
import java.util.Collections;

public class ReverseArray {

	public static void main(String[] args) {
		
		Integer[] arr = {3,4,56,7,8,9};
		
/*		int[] ra = new int[arr.length];
		
		int l = arr.length-1;
		
		for(int i=0; i<ra.length; i++) {
			
			ra[i] = arr[l-i];
		}
		
		for(int i=0; i<ra.length; i++) System.out.print(ra[i] + " , ");   */
		
		Collections.reverse(Arrays.asList(arr));
		for(int i=0; i<arr.length; i++) System.out.print(arr[i] + " , "); 

//		Arrays.stream(arr).sorted(Collections.reverseOrder()).collect(Collectors.toList()).
//			forEach(a -> System.out.println(a));
	}
}