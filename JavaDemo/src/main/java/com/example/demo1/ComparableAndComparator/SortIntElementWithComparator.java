package com.example.demo1.ComparableAndComparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SortIntElementWithComparator {

	public static void main(String[] args) {
		
		Comparator<Integer> com = new Comparator<Integer>() {
			
			public int compare(Integer i , Integer j) {
			
				if(i%10 > j%10)
					return 1;
				else
					return -1;
			}
		};
		
		List<Integer> list = new ArrayList<>();
	
		list.add(10);
		list.add(3);
		list.add(45);
		list.add(5);
		list.add(47);
		list.add(545);
		
//		System.out.println("1 : " + list);
		
//		Collections.sort(list);
		
//		System.out.println("2 : " + list);
		
		Collections.sort(list, com);
		
		System.out.println("3 : " + list);
	}
}