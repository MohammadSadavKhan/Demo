package com.example.demo1.ZLogicalProgram;

import java.util.Arrays;
import java.util.List;

public class Test530 {

	public static void main(String[] args) {
		
		List<Integer> list = Arrays.asList(1,2,3,4,5,6);
		
		int r = 3;
/*		
		List<Integer> result = Stream.concat(list.subList(r, list.size()).stream(), 
				list.subList(0, r).stream()).collect(Collectors.toList());	
		
		System.out.println(result);	*/
/*	
		List<Integer> re = new ArrayList<Integer>();
			
		for(int j=0; j<list.size(); j++) {
					
			if(list.get(j) > r) {
				re.add(list.get(j));
				}
		}
		for(int j=0; j<list.size(); j++) {
				
			if(list.get(j) <= r) {
					re.add(list.get(j));
				}
			}
		System.out.println(re);  */
		
		leftRotate(list, r);
		
		System.out.println(list);
	}
	
	public static void leftRotate(List<Integer> arr, int x) {
        int n = arr.size();
        x = x % n;

        reverse(arr, 0, x - 1);   // step 1
        reverse(arr, x, n - 1);   // step 2
        reverse(arr, 0, n - 1);   // step 3
    }
	
	 public static void reverse(List<Integer> arr, int start, int end) {
        while (start < end) {
            int temp = arr.get(start);
            arr.set(start, arr.get(end));
            arr.set(end, temp);
            
            start++;
            end--;
        }
    }
}
