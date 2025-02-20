package com.example.demo1.logicalExm;

//Write a code to find all pairs of integers from a given integer array such 
//that the sum of these number is 12. [3,5,6,7,-1,4,2]

public class Demo1 {

	public static void pair(int[] arr, int sum) {

		if(arr != null && arr.length > 0 && sum > 0) {
/*			for(int i=0; i<arr.length-1; i++) {
				for(int j=i+1; j<arr.length; j++) {
					if(arr[i]+arr[j] == sum) {
						System.out.println("Pair (" +arr[i] +","+arr[j] +")");
						break;
					}
				}
			} */
			for(int i=0; i<arr.length-2; i++) {
				for(int j=i+1; j<arr.length-1; j++) {
					for(int k= j+1; k<arr.length; k++) {
						if(arr[i]+arr[j]+arr[k] == sum) {
							System.out.println("Pair (" +arr[i] +","+arr[j] +","+arr[k]+")");
							break;
						}
					}
				}
			}
		}
		else {
			System.out.println("Please insert correct input............");
		}
	}
	
	public static void main(String[] args) {
		
		int[] arr = {3,5,6,7,-1,4,2,13,0,12};
		int target = 12;
		
		pair(arr, target);
	}
}