package com.example.demo1.ZLogicalProgram;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

//The frequency of each character in the first list and finding how many times it appears in the second list.
public class Test508 {

	public static void main(String[] args) {
		
		List<Character> list1 = Arrays.asList('a','b','d');
		
		List<Character> list2 = Arrays.asList('a','a','b','c','f');
		
		List<Integer> list3 = new ArrayList<Integer>();
		
		Map<Character, Integer> map = new HashMap<Character, Integer>();
		
		for(int i=0; i< list1.size(); i++) {
			
			int count =0;
			
			for(int j = 0; j< list2.size(); j++) {
			
				if(list1.get(i).equals(list2.get(j))) {
					count++;
				}
			}
			list3.add(count);
			map.put(list1.get(i), count);
		}
		
		System.out.println("List : "+list3);
		System.out.println("====================================");
		
		System.out.println("Map : "+map);
		System.out.println("====================================");
		
		List<Integer> listWithStream = list1.stream()
			   .map(ch -> (int) list2.stream().filter(c -> c.equals(ch)).count())
			   .collect(Collectors.toList());
		
		System.out.println("ListWithStream : "+listWithStream);
		System.out.println("====================================");
		
		Map<Character, Long> mapWithStream = list1.stream()
	            .distinct() // Avoid duplicate characters in result
	            .collect(Collectors.toMap(
	                Function.identity(), // key: character from list1
	                ch -> list2.stream().filter(c -> c.equals(ch)).count() // value: count in list2
	            ));
			 System.out.println("MapWithStream : "+mapWithStream);
			 System.out.println("====================================");
	}
}