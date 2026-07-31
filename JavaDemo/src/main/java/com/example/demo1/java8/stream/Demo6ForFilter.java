package com.example.demo1.java8.stream;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Demo6ForFilter {

	public static void main(String[] args) {
		
		List<Employee> list = new ArrayList<Employee>();
		
		list.add(new Employee(19, "Rahul", 19809d));
		list.add(new Employee(23, "Rohit", 243d));
		list.add(new Employee(2, "Amit", 32423d));
		list.add(new Employee(45, "Priya", 234243d));
		list.add(new Employee(21, "Bala", 3222d));
		list.add(new Employee(45, "Sumit", 2342d));
		
		list.forEach(System.out::println);
		System.out.println("============================================");
		
		List<Employee> list1 = new ArrayList<Employee>();
		
		for(Employee employee : list) {
			if(employee.getSalary() > 2342d) {
				list1.add(employee);
			}
		}
		
		list1.forEach(e -> System.out.println(e));
		System.out.println("============================================");
		
		List<Employee> list2 = list.stream().filter(e -> e.getSalary() > 2000d).collect(Collectors.toList());
		
		list2.forEach(System.out::println);
		System.out.println("============================================");
		
		list.stream().filter(e -> e.getSalary() > 1000d).forEach(e -> System.out.println(e));
		System.out.println("============================================");
	}
}