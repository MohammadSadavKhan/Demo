package com.example.demo1.ZLogicalProgram;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

//Find two integers from list that has highest sum
public class Test523 {

public static void main(String[] args) {
		
		List<Integer> list = Arrays.asList(45,4,2,56,8,90, 30);
		
		Map<Integer, List<Integer>> map = new TreeMap<Integer, List<Integer>>();
		
		int sum = 0;
		
		List<Integer> result = null;
		
		for(int i=0; i< list.size(); i++) {
			
			for(int j=0; j< list.size(); j++) {
				if(i != j) {
					
					map.put(list.get(i) + list.get(j), Arrays.asList(list.get(i) , list.get(j)));
					
					if(sum < list.get(i) + list.get(j)) {
					
						sum = list.get(i) + list.get(j);
				
						result = new ArrayList<Integer>();
						
						result.add(list.get(i));
						result.add(list.get(j));
					}	
				}
			}
		}
		
		System.out.println("Result : "+ result);
		System.out.println("Map : "+ map.values().toArray()[map.size()-1]);
		System.out.println("==============================");
		
		list.stream().sorted(Comparator.reverseOrder()).limit(2).
			forEach(l -> System.out.println(l));
		System.out.println("==============================");
		
		System.out.println("Through Stream API : "+ list.stream().sorted(Comparator.reverseOrder()).limit(2)
						.mapToInt(i -> i.intValue()).sum());
	}
}