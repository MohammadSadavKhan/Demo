package com.example.demo1.ZLogicalProgram;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

//Find min, max and count elements from array.
public class Test104 {

	public static void main(String[] args) {
		
		List<Integer> list = Arrays.asList(5,6,4,3,1,9,54,5,6,7,120);
		
		int count = (int) list.stream().count();
		
//		System.out.println("Count : "+count +" : "+list.size());
		
//		int min = list.stream().min(Comparator.comparingInt(Integer :: valueOf)).get();
		
		int min = list.stream().sorted().limit(1).findFirst().get();
		
		System.out.println("Min : "+min);
		
//		int max = list.stream().max(Comparator.comparingInt(Integer :: valueOf)).get();
		
		int max = list.stream().sorted(Comparator.reverseOrder()).findFirst().get();
		
		System.out.println("Max : "+max);
		
		int[] arr = {5,6,4,3,1,9,54,5,6,7,120};
		
		int minimum = Test104.minValue(arr);
		int maximun = Test104.maxValue(arr);
		
		System.out.println("Min : "+minimum +" , Max : "+maximun);
	}

	private static int minValue(int[] arr) {
		
/*		int min = arr[0];
		
		for(int i=1; i<arr.length; i++) {
			if(min < arr[i]) {
				min = arr[i];
			}
		}
		
		return min; */
		
//		return Arrays.stream(arr).sorted().findFirst().getAsInt();
		
		return Arrays.stream(arr).min().getAsInt();
	}

	private static int maxValue(int[] arr) {
/*		
		int max = arr[0];
		
		for(int i=1; i<arr.length; i++) {
			if(max > arr[i]) {
				max = arr[i];
			}
		}
		
		return max;	*/
		
		return Arrays.stream(arr).max().getAsInt();
	}
}