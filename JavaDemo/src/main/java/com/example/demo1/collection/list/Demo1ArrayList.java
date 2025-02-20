package com.example.demo1.collection.list;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Demo1ArrayList {

	public static void main(String[] args) {
		
		List<Student> list = new ArrayList<Student>();
		
		list.add(new Student(23, "Rahul", 29));
		list.add(new Student(4, "Raj", 32));
		list.add(new Student(3, "Sadav", 25));
		list.add(new Student(1, "Shubham", 27));
		list.add(new Student(4, "Amit", 28));
		list.add(new Student(44, "Raj", 10));
		
/*		List<Student> linkedList = new LinkedList<Student>();
		
		linkedList.add(new Student(23, "Rahul", 29));
		linkedList.add(new Student(4, "Raj", 32));
		linkedList.add(new Student(3, "Sadav", 25));
		linkedList.add(new Student(1, "Shubham", 27));
		linkedList.add(new Student(4, "Raj", 28));
		linkedList.add(new Student(44, "Raj", 10));
		
		linkedList.stream().forEach(s -> System.out.println(s)); */

//		System.out.println(list);
		
//		list.forEach(s -> System.out.println(s));
		
//		list.stream().forEach(s -> System.out.println(s));
		
/*		Collections.sort(list);
			list.forEach(s -> System.out.println(s)); */
		
/*		Comparator<Student> com = (s1, s2) -> s1.getId() > s2.getId() ? 1: -1;
		
		Collections.sort(list, com);
		
		list.forEach(s -> System.out.println(s)); */
		
/*		List<Student> sortedListById = list.stream().sorted(Comparator.comparing(Student :: getId))
				.collect(Collectors.toList());
		
		sortedListById.forEach(s -> System.out.println(s)); */
		
/*		List<Student> sortedListByAge = list.stream().sorted(Comparator.comparing(Student :: getAge)).
				collect(Collectors.toList());
		
		sortedListByAge.forEach(s -> System.out.println(s)); */
		
//		List<Student> sortedListByName = list.stream().sorted(Comparator.comparing(Student :: getName))
//				.collect(Collectors.toList());
		
/*		List<Student> sortedListByName = list.stream().sorted((s1,s2) -> s1.getName().compareTo(s2.getName()))
				.collect(Collectors.toList());
		
		sortedListByName.forEach(s -> System.out.println(s)); */
		
		List<Student> sortedListByNameAndAge = list.stream().sorted(Comparator.comparing(Student :: getName).
				thenComparing(Student :: getAge)).collect(Collectors.toList());
		
		sortedListByNameAndAge.forEach(s -> System.out.println(s));
	}
}