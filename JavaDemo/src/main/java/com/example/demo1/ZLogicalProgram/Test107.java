package com.example.demo1.ZLogicalProgram;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

//Sort list of string.
public class Test107 {

	public static void main(String[] args) {
		
		List<Employee> list = new ArrayList<Employee>();
		
		list.add(new Employee(19, "Rahul", 34, "IT", 19809d)); 
		list.add(new Employee(23, "Rohit", 45, "IT",  243d));
		list.add(new Employee(2, "Amit", 26, "IT",  32423d)); 	
		list.add(new Employee(45, "Priya", 23, "IT",  234243d));
		list.add(new Employee(21, "Bala", 29, "IT",  3222d)); 
		list.add(new Employee(45, "Sumit", 41, "IT",  2342d));
		list.add(new Employee(23, "Amit", 38, "IT", 243d));
		
		list.add(new Employee(23, "Rahul", 29, "IT", 109d));
		list.add(new Employee(4, "Raj", 32, "Finance", 243d));
		list.add(new Employee(3, "Sadav", 25,"Finance", 32423d));
		list.add(new Employee(1, "Shubham", 27, "IT", 234243d));
		list.add(new Employee(4, "Amit", 28, "Marking", 2342d));
		list.add(new Employee(44, "Raj", 10, "Finance", 3222d));
		list.add(new Employee(44, "Boby", 10, "Marking", 8790d));
		list.add(new Employee(23, "Amit", 18, "IT", 243d));
		
// Employee in asc based on salary		
		List<Employee> empInAsc = list.stream().sorted(Comparator.comparing(Employee :: getSalary)).
				collect(Collectors.toList());
				
		empInAsc.forEach(e -> System.out.println(e));
		System.out.println("========================================================================");	
		
// Employee in dsc based on salary			
		List<Employee> empInDsc = list.stream().sorted(Comparator.comparing(Employee :: getSalary).reversed()).
				collect(Collectors.toList());
		
		empInDsc.forEach(e -> System.out.println(e));
		System.out.println("========================================================================");
		
//Employee with is having second max salary
		Optional<Employee> employeeHavingSecondMaxSalary = list.stream().
				sorted(Comparator.comparing(Employee :: getSalary).reversed()).
				limit(2).skip(1).findFirst();
		
		if(employeeHavingSecondMaxSalary.isPresent()) 
			System.out.println("EmployeeHavingSecondMaxSalary : "+employeeHavingSecondMaxSalary.get());
		else
			System.out.println("No record found !!!!!");
		System.out.println("====================================================");
		
// 3rd lowest salary	
		Optional<Employee> emp = list.stream().sorted((e1,e2) -> e1.getSalary() > e2.getSalary() ? 1:-1)
				.skip(2).findFirst();
		
		if(emp.isPresent()) 
			System.out.println(emp.get());
		else
			System.out.println("No record found !!!!!");
		System.out.println("====================================================");
		
		double salary = list.stream().sorted(Comparator.comparing(Employee :: getSalary).reversed())
				.limit(1).findFirst().get().getSalary();
		System.out.println("Salary : "+salary);		
		System.out.println("====================================================");
		
//	highest salary based on department.	
		Map<String, Optional<Employee>> highestSalaryByDept =
	            list.stream().collect(Collectors.groupingBy(Employee::getDepartmnt,
	                    	Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))));
		
		highestSalaryByDept.forEach((k, v) ->
        System.out.println(k + " -> " + v.get().getSalary()));
		System.out.println("====================================================");
		
/*		list.stream().collect(Collectors.groupingBy(Employee::getDepartmnt,
				Collectors.maxBy(Comparator.comparing(Employee::getSalary))));	*/
		
		Map<String, Employee> result = list.stream().collect(Collectors.groupingBy(
					Employee :: getDepartmnt, Collectors.collectingAndThen(Collectors.maxBy(
							Comparator.comparingDouble(Employee :: getSalary)), Optional :: get))); 
		
		result.forEach((k,v) -> System.out.println(k +" : "+v.getSalary()));
	}
}