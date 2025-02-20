package com.example.demo1.array;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Demo3SortArray {

	public static void main(String[] args) {
		
		Integer[] arr  = {34,66,8,3,5,6,8,8,532,5,6,66};
		
/*		List<Integer> list = Arrays.stream(arr).sorted().collect(Collectors.toList());
		
		System.out.println(list); */
		
/*		Collections.sort(Arrays.asList(arr));
		
		for (int i : arr) {
			System.out.println(i);
		} */
		
		for(int i=0; i< arr.length; i++) {
			for(int j=i; j<arr.length; j++) {
				if(arr[i] > arr[j]) {
					int temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
		}
		
		for(int i=0; i< arr.length; i++) System.out.println(arr[i]);
	}
}