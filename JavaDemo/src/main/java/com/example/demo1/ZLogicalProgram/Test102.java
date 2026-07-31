package com.example.demo1.ZLogicalProgram;

import java.sql.Time;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

//Sort and filter data by using Comparable and Comparator interface and stream API.
public class Test102 {

	public static void main(String[] args) {
		
		List<Employee> list = new ArrayList<Employee>();
		
		list.add(new Employee(23, "Rahul", 29, "IT", 109d));
		list.add(new Employee(4, "Raj", 32, "Finance", 243d));
		list.add(new Employee(3, "Sadav", 25,"Finance", 32423d));
		list.add(new Employee(1, "Shubham", 27, "IT", 234243d));
		list.add(new Employee(4, "Amit", 28, "Marking", 2342d));
		list.add(new Employee(44, "Raj", 10, "Finance", 3222d));
		list.add(new Employee(44, "Boby", 10, "Marking", 8790d));
		list.add(new Employee(23, "Amit", 18, "IT", 243d));
		
//		System.out.println(list);
//		System.out.println("------------------------------------------------");
/*		
//sort by using Comparable interface		
		Collections.sort(list);
		list.forEach(s -> System.out.println(s));
		System.out.println("------------------------------------------------"); 	*/

/*		
//sort by using Comparator interface
		Comparator<Employee> com = (e1, e2) -> e1.getId() > e2.getId() ? 1 : -1;
		
		Collections.sort(list, com);
		
		list.stream().forEach(e -> System.out.println(e));
		System.out.println("------------------------------------------------");	*/
/*		
//sort list by id using stream API
		List<Employee> sortedListById = list.stream().sorted(Comparator.comparing(Employee :: getId)).
				collect(Collectors.toList());
		sortedListById.stream().forEach(e -> System.out.println(e));
		System.out.println("------------------------------------------------"); */
/*		
		List<Employee> sortedListByAge = list.stream().sorted(Comparator.comparing(Employee :: getAge))
				.collect(Collectors.toList());
		sortedListByAge.forEach(s -> System.out.println(s)); 
		System.out.println("------------------------------------------------"); */
		
/*		
		List<Employee> sortedListByName = list.stream().sorted(Comparator.comparing(Employee :: getName))
				.collect(Collectors.toList());
		sortedListByName.forEach(s -> System.out.println(s)); 
		System.out.println("------------------------------------------------"); 	*/
		
/*		
		List<Employee> sortedListByName = list.stream().sorted((s1,s2) -> s1.getName().compareTo(s2.getName()))
				.collect(Collectors.toList());
		sortedListByName.forEach(s -> System.out.println(s)); 
		System.out.println("------------------------------------------------"); 	*/
/*
		List<Employee> sortedByIdDesc = list.stream().sorted(Comparator.comparing(Employee :: getId).reversed()).
				collect(Collectors.toList());
		sortedByIdDesc.forEach(s -> System.out.println(s)); 
		System.out.println("------------------------------------------------"); */
/*		
		List<Employee> sortedByIdAndNameAsc = list.stream().sorted(Comparator.comparing(Employee :: getId).
				thenComparing(Employee :: getName)).collect(Collectors.toList());
		sortedByIdAndNameAsc.forEach(s -> System.out.println(s)); 
		System.out.println("------------------------------------------------");		*/
		
/*		List<Employee> sortedByIdAndNameDesc = list.stream().sorted(Comparator.comparing(Employee :: getId).reversed().
					thenComparing(Employee :: getName)).collect(Collectors.toList());
		sortedByIdAndNameDesc.forEach(s -> System.out.println(s)); 
		System.out.println("------------------------------------------------"); */
		
		List<Employee> sortBySalaryAsc = list.stream().sorted(Comparator.comparing(Employee :: getSalary))
				.collect(Collectors.toList());
		sortBySalaryAsc.forEach(s -> System.out.println(s));
		System.out.println("------------------------------------------------------------------");
		
		List<Employee> sortBySalaryDsc = list.stream().sorted(Comparator.comparing(Employee :: getSalary).reversed())
				.collect(Collectors.toList());
		sortBySalaryDsc.forEach(s -> System.out.println(s));
		System.out.println("------------------------------------------------------------------"); 					
		
//To find the employees who are still in the office (those where logOutTime is null),		
		
		List<Employee> l = new ArrayList<Employee>();
		
		l.add(new Employee(23, "Rahul", 29, "IT", 109d, Time.valueOf("09:00:00"), Time.valueOf("18:00:00")));
		l.add(new Employee(4, "Raj", 32, "Finance", 243d, Time.valueOf("09:30:20"), Time.valueOf("20:15:00")));
		l.add(new Employee(3, "Sadav", 25,"Finance", 32423d, Time.valueOf("11:45:00"), Time.valueOf("14:00:00")));
		l.add(new Employee(1, "Shubham", 27, "IT", 234243d, Time.valueOf("09:00:00")));
		l.add(new Employee(4, "Amit", 28, "Marking", 2342d, Time.valueOf("12:23:20"), Time.valueOf("20:20:00")));
		l.add(new Employee(44, "Raj", 10, "Finance", 3222d, Time.valueOf("09:30:00"), Time.valueOf("19:30:00")));
		l.add(new Employee(44, "Boby", 10, "Marking", 8790d, Time.valueOf("11:45:00")));
		
		List<Employee> result = list.stream().filter(e -> e.getLogOutTime() == null)
				.collect(Collectors.toList());
		
		System.out.println(result);
	}
}