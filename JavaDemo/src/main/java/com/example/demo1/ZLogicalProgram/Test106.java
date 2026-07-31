package com.example.demo1.ZLogicalProgram;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

//Sort list of string.
public class Test106 {

	public static void main(String[] args) {
		 
		List<String> list = new ArrayList<String>();
		
		list.add("Sumit");
		list.add("Rahul");
		list.add("Vinay");
		list.add("Pankaj");
		list.add("Priya");
		
		List<String> sortedListAsc1 = list.stream().sorted().collect(Collectors.toList());
		System.out.println(sortedListAsc1);
		System.out.println("=====================================");
		
		List<String> sortedListAsc2 = list.stream().sorted(Comparator.naturalOrder())
						.collect(Collectors.toList());
		System.out.println(sortedListAsc2);
		System.out.println("=====================================");
		
		List<String> sortedListAsc3 = list.stream().sorted((l1,l2) -> l1.compareTo(l2))
				.collect(Collectors.toList());
		System.out.println(sortedListAsc3);
		System.out.println("=====================================");

		List<String> sortedListDsc4 = list.stream().sorted(Comparator.reverseOrder())
				.collect(Collectors.toList());
		System.out.println(sortedListDsc4);
		System.out.println("=====================================");
	}
}