package com.example.demo1.collection.set;

import java.util.HashSet;
import java.util.Set;

public class Demo1HashSet {

	public static void main(String[] args) {
		 
		Set<Integer> set = new HashSet<>();
		
		set.add(45);
		set.add(3);
		set.add(212);
		set.add(54);
		set.add(5);
		set.add(null);
		set.add(3);
		set.add(null);
		
		System.out.println(set.size() +" : "+set);
	}
}