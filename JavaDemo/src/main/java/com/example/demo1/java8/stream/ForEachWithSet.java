package com.example.demo1.java8.stream;

import java.util.HashSet;
import java.util.Set;

public class ForEachWithSet {

	public static void main(String[] args) {
		
		Set<Employee> set = new HashSet<Employee>();
		
		set.add(new Employee(19, "Rahul", 19809d));
		set.add(new Employee(23, "Rohit", 243d));
		set.add(new Employee(2, "Amit", 32423d));
		set.add(new Employee(45, "Priya", 234243d));
		set.add(new Employee(21, "Bala", 3222d));
		set.add(new Employee(45, "Sumit", 2342d));
		
		System.out.println(set);
		System.out.println("***********************************************");
		
//Normal for loop
		for(Employee e : set)
			System.out.println(e);
		System.out.println("***********************************************");
		
//forEach loop
		set.forEach(s -> System.out.println(s));
		System.out.println("***********************************************");
		
//forEach loop with stream
		set.stream().forEach(s -> System.out.println(s));
		System.out.println("***********************************************");
	}
}