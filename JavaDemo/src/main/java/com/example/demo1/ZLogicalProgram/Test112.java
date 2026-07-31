package com.example.demo1.ZLogicalProgram;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;

//Find employees whose salary is greater than 5000 by using Predicate, Supplier and comsumer.
public class Test112 {

	public static void main(String[] args) {
		
		// Supplier to provide employees list
		
		Supplier<List<Employee>> employeeSupplier = () -> {
			
			List<Employee> list = new ArrayList<>();
			
			list.add(new Employee(23, "Rahul", 29, "IT", 109d));
			list.add(new Employee(4, "Raj", 32, "Finance", 243d));
			list.add(new Employee(3, "Sadav", 25,"Finance", 32423d));
			list.add(new Employee(1, "Shubham", 27, "IT", 234243d));
			list.add(new Employee(4, "Amit", 28, "Marking", 2342d));
			list.add(new Employee(44, "Raj", 10, "Finance", 3222d));
			list.add(new Employee(44, "Boby", 10, "Marking", 8790d));
			list.add(new Employee(23, "Amit", 18, "IT", 243d));
			
			return list;
		};
		
		 // Predicate to filter employees with salary > 5000
		Predicate<Employee> highSalaryPredicate = emp -> emp.getSalary() > 5000d;
		
		// Get employee list from supplier
        List<Employee> employees = employeeSupplier.get();
        
        Consumer<Employee> com = e -> System.out.println(e);

        System.out.println("Employees with salary more than 5000:");
        
        employees.stream().filter(highSalaryPredicate).forEach(com);
	}
}