package com.example.demo1.collection.map.treeMap;

import java.util.Map;
import java.util.TreeMap;

public class Demo1 {

	public static void main(String[] args) {

		Map<Integer, String> map = new TreeMap<Integer, String>();
		
		map.put(30, "Fine-all");
		map.put(23, "Hello");
		map.put(2, "Hii");
		map.put(45, "Fine");
		
		System.out.println(map);
	}
}