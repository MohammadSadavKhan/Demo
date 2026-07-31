package com.example.demo1.ZLogicalProgram;

import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

import org.aspectj.apache.bcel.generic.RET;

public class Test110 {

	public static void main(String[] args) {
		
		Map<Integer, String> map = new HashMap<Integer, String>();
		
		map.put(23, "Manish");
		map.put(25, "Kapil");
		map.put(30, "Jay");
		map.put(2, "Ram");
		map.put(35, "Rahul");
		map.put(5, "Manish");
		map.put(15, "Raeesh");
		
		Map<Integer, String> sortByKey =  map.entrySet().stream().
				sorted(Map.Entry.comparingByKey()).
				collect(Collectors.toMap(Map.Entry :: getKey, Map.Entry :: getValue,
						(o1, o2) -> o1, LinkedHashMap :: new));
			System.out.println(sortByKey);
			
		Map<Integer, String> sortByValue = map.entrySet().stream().
					sorted(Comparator.comparing((Map.Entry<Integer, String> m) -> m.getValue())).
				collect(Collectors.toMap(Map.Entry :: getKey, Map.Entry :: getValue,
						(o1, o2) -> o1, LinkedHashMap :: new));	
			System.out.println(sortByValue);	
			
		Map<Integer, String> result = map.entrySet().stream()
				.sorted(Map.Entry.comparingByValue())
					.collect(Collectors.toMap(Map.Entry :: getKey, Map.Entry :: getValue,
						(o1, o2) -> o1, LinkedHashMap :: new));
		System.out.println(result);
	}	
}