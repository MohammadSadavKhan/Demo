package com.example.demo1.ZLogicalProgram;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

//Insert data in map and sort data by key and value
public class Test103 {

	public static void main(String[] args) {
		
		Map<Integer, String> map = new HashMap<Integer, String>();
		
		map.put(23, "Manish");
		map.put(25, "Kapil");
		map.put(3, "Jay");
		map.put(23, "Ram");
		map.put(35, "Rahul");
		map.put(41, "Kamal");
		
//		System.out.println(map);
/*		
		for(Entry<Integer, String> m : map.entrySet()) {
			System.out.println(m);	
		} */
		
//		map.forEach((e,v) -> System.out.println(e +" : "+v));
		
		Map<Integer, String> sortByKey = map.entrySet().stream().sorted(Map.Entry.comparingByKey()).
				collect(Collectors.toMap(Map.Entry :: getKey, Map.Entry :: getValue,
					(o1, o2) -> o1, LinkedHashMap :: new));
		System.out.println(sortByKey);
		
		Map<Integer, String> sortByValue = map.entrySet().stream().sorted(Map.Entry.comparingByValue()).
				collect(Collectors.toMap(Map.Entry :: getKey, Map.Entry :: getValue,
						(o1, o2) -> o1, LinkedHashMap :: new));
		System.out.println(sortByValue);
	}
}