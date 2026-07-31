package com.example.demo1.ZLogicalProgram;

public class Test521 {
	
	public static void printArray(int[] a) {
		for(int i=0; i<a.length; i++) {
			System.out.print(a[i] + " ");
		}
		System.out.println("");
	}
	
	public static void swap(int[] a, int i, int j) {
		int temp = a[i];
		a[i] =a[j];
		a[j] = temp;
	}
	
	public static void printPermutation(int[] a, int currentIndex) {
		if(currentIndex == a.length -1) {
			printArray(a);
			return;
		}
		
	//	HashSet<Integer> set = new HashSet<Integer>();
		
		for (int i = currentIndex; i < a.length; i++) {
			
		/* use below logic if duplicate elements are available in array.	
		  if(set.contains(a[i])) {
				continue;
			}
			
			set.add(a[i]); */
				
			swap(a, i, currentIndex);
			printPermutation(a, currentIndex+1);
			swap(a, i, currentIndex);
		}
		
	}
	
	public static void main(String[] args) {

		int[] a = {1,2,3,2,2,2};
		
		printPermutation(a, 0);
	}
}