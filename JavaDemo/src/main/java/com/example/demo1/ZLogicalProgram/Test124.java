package com.example.demo1.ZLogicalProgram;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

//Find list palindrome string from given input
public class Test124 {

public static void main(String[] args) {
		
		char[] arr = {'H', 'e', 'l', 'l', 'o'};
/*		
		char[] result = new char[arr.length];
		
		for(int i=0; i<arr.length; i++) {
			result[i] = arr[arr.length-1-i];
		}
		
		System.out.println("Original: " + Arrays.toString(arr));
        System.out.println("Reversed: " + Arrays.toString(result));	*/
		
		System.out.println("Original: " + Arrays.toString(arr));
/*		
		int left = 0, right = arr.length-1;
		
		while(left < right) {
			
			char temp = arr[left];
			arr[left] = arr[right];
			arr[right] = temp;
			
			left++;
			right--;
		}
		System.out.println("Reversed: " + Arrays.toString(arr));	*/
		
		char[] result = IntStream.range(0, arr.length)
                		.mapToObj(i -> arr[arr.length - 1 - i])
                			.collect(StringBuilder::new, StringBuilder::append, StringBuilder::append)
                				.toString().toCharArray();
		System.out.println("Reversed: " + Arrays.toString(result));
	}
}