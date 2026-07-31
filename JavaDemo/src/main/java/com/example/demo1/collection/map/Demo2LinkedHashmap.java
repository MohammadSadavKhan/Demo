package com.example.demo1.collection.map;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

public class Demo2LinkedHashmap {

	public static void main(String[] args) {
		
		Map<Integer, String> map = new LinkedHashMap<Integer, String>();
		
		map.put(23, "Manish");
		map.put(25, "Kapil");
		map.put(3, "Jay");
		map.put(23, "Ram");
		map.put(35, "Rahul");
		map.put(null, "Amit");
		
		System.out.println(map);
		System.out.println("------------------------------------");
		
		for(Entry<Integer, String> e : map.entrySet())
			System.out.println(e.getKey() +" : "+e.getValue());
		
		System.out.println("-------------------------");
		
		map.forEach((k,v) -> System.out.println(k +" : "+v));
	}
}