package com.example.demo1.collection.set;

import java.util.Set;
import java.util.TreeSet;

public class Demo3TreeSet {

	public static void main(String[] args) {
		 
		Set<Integer> set = new TreeSet<>();
		
		set.add(45);
		set.add(3);
		set.add(212);
		set.add(54);
		set.add(5);
		set.add(3);
//Null not allow in tree set
//		set.add(null);
		
		System.out.println(set.size() +" : "+set);
	}
}