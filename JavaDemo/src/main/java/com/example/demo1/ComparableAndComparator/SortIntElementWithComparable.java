package com.example.demo1.ComparableAndComparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SortIntElementWithComparable {

	public static void main(String[] args) {
		 
		List<Student> students = new ArrayList<Student>();
		
		students.add(new Student(32, "Sadav"));
		students.add(new Student(21, "Aman"));
		students.add(new Student(45, "Joy"));
		students.add(new Student(22, "Rahul"));
		
		Collections.sort(students);
		
		System.out.println(students);
		
		students.forEach(s -> System.out.println(s));
		System.out.println("===========================");
		students.stream().forEach(s -> System.out.println(s));
	}
}