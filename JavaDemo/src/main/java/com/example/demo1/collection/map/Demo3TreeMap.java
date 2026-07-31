package com.example.demo1.collection.map;

import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;

public class Demo3TreeMap {

	public static void main(String[] args) {
		
		Map<Integer, String> map = new TreeMap<Integer, String>();
		
		map.put(23, "Manish");
		map.put(25, "Kapil");
		map.put(3, "Jay");
		map.put(23, "Ram");
		map.put(35, "Rahul");
		
		System.out.println(map);
		System.out.println("------------------------------------");
		
		for(Entry<Integer, String> e : map.entrySet())
			System.out.println(e.getKey() +" : "+e.getValue());
		
		System.out.println("-------------------------");
		
		map.forEach((e,v) -> System.out.println(e +": "+v));
	}
}