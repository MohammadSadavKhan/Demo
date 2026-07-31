package com.example.demo1.collection.list;

import java.util.LinkedList;
import java.util.List;

public class Demo1LinkedList {

	public static void main(String[] args) {
		
		List<Student> linkedList = new LinkedList<Student>();
		
		linkedList.add(new Student(23, "Rahul", 29));
		linkedList.add(new Student(4, "Raj", 32));
		linkedList.add(new Student(3, "Sadav", 25));
		linkedList.add(new Student(1, "Shubham", 27));
		linkedList.add(new Student(4, "Amit", 28));
		linkedList.add(new Student(44, "Raj", 10));
		
		System.out.println(linkedList);
		
		linkedList.remove(3);
		
		linkedList.stream().forEach(s -> System.out.println(s));
	}
}