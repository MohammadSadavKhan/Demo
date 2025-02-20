package com.example.demo1.logicalExm;

import java.time.Duration;
import java.time.LocalTime;
import java.util.Arrays;

public class SortArray {

	public static void main(String[] args) {

		Integer[] arr = {34,6,4,124,9,45,65,7,76,34,32,32,32,5,7,8,9,33,3,4,5,6,7,7,7,2};

		int temp;
		
		LocalTime startTime = LocalTime.now();
		
/*		for(int i=0; i<arr.length; i++) {
			for(int j=i+1; j<arr.length; j++) {
				if(arr[i] > arr[j]) {
					temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
		} */
		
		Arrays.asList(arr).stream().sorted();
		
/*		Comparator<Integer> com = new Comparator<Integer>() {
			
			public int compare(Integer i , Integer j) {
				if(i > j)
					return 1;
				else
					return -1;
			}
		};
		
		Collections.sort(Arrays.asList(arr), com);  */
		
		for (int i : arr)
			System.out.println(i);
		
		LocalTime endTime = LocalTime.now();
		
		 // find difference
        Duration duration = Duration.between(startTime, endTime);
        long differenceInNano = duration.getNano();
        
        System.out.println("\nExecution time - "
                + differenceInNano + " ns");
	}
}