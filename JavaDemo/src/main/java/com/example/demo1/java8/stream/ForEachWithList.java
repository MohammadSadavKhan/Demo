package com.example.demo1.java8.stream;

import java.util.ArrayList;
import java.util.List;

public class ForEachWithList {

	public static void main(String[] args) {
		
		List<Employee> list = new ArrayList<Employee>();
		
		list.add(new Employee(19, "Rahul", 19809d));
		list.add(new Employee(23, "Rohit", 243d));
		list.add(new Employee(2, "Amit", 32423d));
		list.add(new Employee(45, "Priya", 234243d));
		list.add(new Employee(21, "Bala", 3222d));
		list.add(new Employee(45, "Sumit", 2342d));
		
/*		for(Employee e : list) {
			System.out.println(e);
		} 
		System.out.println("***********************************************"); */
			
		
//forEach loop
/*		list.forEach(s -> System.out.println(s));
		System.out.println("***********************************************"); */
		
//forEach loop with stream
		list.stream().forEach(s -> System.out.println(s));
		System.out.println("***********************************************");
	}
}