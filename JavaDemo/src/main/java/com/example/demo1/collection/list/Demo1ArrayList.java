package com.example.demo1.collection.list;

import java.util.ArrayList;
import java.util.List;

public class Demo1ArrayList {

	public static void main(String[] args) {
		
		List<Student> list = new ArrayList<Student>();
		
		list.add(new Student(23, "Rahul", 29));
		list.add(new Student(4, "Raj", 32));
		list.add(new Student(3, "Sadav", 25));
		list.add(new Student(1, "Shubham", 27));
		list.add(new Student(4, "Amit", 28));
		list.add(new Student(44, "Raj", 10));
		
		System.out.println(list);
		
		list.remove(4);

		list.forEach(s -> System.out.println(s));
		
		list.stream().forEach(s -> System.out.println(s));
	}
}