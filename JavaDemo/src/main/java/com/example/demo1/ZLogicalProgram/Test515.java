package com.example.demo1.ZLogicalProgram;

import java.util.Arrays;

//Sum of array elements
public class Test515 {

	public static void main(String[] args) {
		
		int[] arr = {34,6,4,124,9,45,65,7,76,34,32,32,32,5,7,8,9,33,3,4,5,6,7,7,7,2};
		
		int sum = 0;
		
		for(int i=0; i<arr.length; i++) {
			sum += arr[i];
		}
		
//		sum = Arrays.asList(arr).stream().reduce(0, Integer::sum);
		
		sum = Arrays.stream(arr).sum();
		
		System.out.println("Sum of array elements are : "+sum);
		
		Arrays.stream(arr).forEach(a->System.out.print(a +" , "));
	}
}