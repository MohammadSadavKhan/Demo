package com.example.demo1.collection.map;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

public class Demo1 {

	public static void main(String[] args) {

		Map<Integer, String> map = new HashMap<Integer, String>();
		
		map.put(23, "Manish");
		map.put(25, "Kapil");
		map.put(3, "Jay");
		map.put(23, "Ram");
		map.put(35, "Rahul");
		
//		System.out.println(map);
		
/*		for(Entry<Integer, String> e : map.entrySet())
			System.out.println(e.getKey() +" : "+e.getValue()); */
		
//		map.forEach((k, v) -> System.out.println(k +" : "+v));
		
/*		Map<Integer, String> sortByKey = map.entrySet().stream().sorted(Map.Entry.comparingByKey()).
				collect(Collectors.toMap(Map.Entry :: getKey, Map.Entry :: getValue,
				(o1, o2) -> o1, LinkedHashMap :: new));
		
		System.out.println(sortByKey); */
		
		Map<Integer, String> sortByValue = map.entrySet().stream().sorted(Map.Entry.comparingByValue()).
				collect(Collectors.toMap(Map.Entry :: getKey, Map.Entry :: getValue,
				(o1, o2) -> o1, LinkedHashMap :: new));
		
		sortByValue.forEach((k,v) -> System.out.println(k +" : "+v));
	}
}