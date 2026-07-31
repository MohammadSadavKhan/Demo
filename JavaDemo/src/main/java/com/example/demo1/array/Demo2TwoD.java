package com.example.demo1.array;

public class Demo2TwoD {

	public static void main(String[] args) {
		
		int[][] arr = new int[2][];
		
		arr[0] = new int[3];
		arr[1] = new int[4];
		
		int count =1 ;
		
		for(int row=0; row<arr.length; row++) {
			
			for(int col =0; col< arr[row].length; col++) {
				arr[row][col] = count++;
			}
		}

		for(int row=0; row<arr.length; row++) {
			
			for(int col =0; col< arr[row].length; col++) {
				System.out.println("arr["+row+"]["+col+"] = " + arr[row][col]);
			}
		}
	}
}