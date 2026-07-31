package com.example.demo1.java8.stream;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class ForEachWithMap {

	public static void main(String[] args) {
		
		Map<Integer, Employee> map = new HashMap<Integer, Employee>();
		
		map.put(43, new Employee(19, "Rahul", 19809d));
		map.put(4, new Employee(23, "Rohit", 243d));
		map.put(56, new Employee(2, "Amit", 32423d));
		map.put(12, new Employee(45, "Priya", 234243d));
		map.put(8, new Employee(21, "Bala", 3222d));
		map.put(67, new Employee(45, "Sumit", 2342d));
		
//		System.out.println(map);
		
		//Normal for loop
		for(Entry<Integer, Employee> entry : map.entrySet()) {
			System.out.println(entry.getKey() +" : "+entry.getValue());
		}
		System.out.println("***************************************************");
		
		//use forEach with lambda expression
		map.forEach((k,v) -> System.out.println(k+" : "+v));
		System.out.println("***************************************************");
	}
}