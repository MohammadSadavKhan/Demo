package com.example.demo1.logicalExm;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.stream.Collectors;

public class FindMinMaxNum {

	public static int minValue(int[] arr) {
		
/*		int min = arr[0];
		
		for(int i=1; i<arr.length; i++) {
			if(arr[i] < min)
				min = arr[i];
		}
		
		return min; */
		
//		return Arrays.stream(arr).sorted().findFirst().getAsInt();
		
		return Arrays.stream(arr).min().getAsInt();
	}

	public static int maxValue(int[] arr) {
		
	/*	int max = arr[0];
		
		for(int i=1; i<arr.length; i++) {
			if(arr[i] > max)
				max = arr[i];
		}
		
		return max; */
		
		return Arrays.stream(arr).max().getAsInt();
	}
	
	public static void main(String[] args) {
		
		int[] arr = {4,6,8,9,2,63,2,90,6,1,0,234};
		
		int min = FindMinMaxNum.minValue(arr);
		int max = FindMinMaxNum.maxValue(arr);
		
		System.out.println("Min : "+min +" , Max : "+max);
	}
}