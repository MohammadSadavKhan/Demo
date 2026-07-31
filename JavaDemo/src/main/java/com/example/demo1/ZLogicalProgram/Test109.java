package com.example.demo1.ZLogicalProgram;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

//Filter employee by name and get second highest salary.
public class Test109 {

	public static void main(String[] args) {

		List<Employee> list = new ArrayList<Employee>();
		
		list.add(new Employee(23, "Jyoti", 32, "IT",  234090L));
		list.add(new Employee(5, "Priya", 29, "IT",  4535L));
		list.add(new Employee(26, "Amit", 40, "IT",  456456L));
		list.add(new Employee(76, "Rahul", 55, "IT",  47657L));
		list.add(new Employee(2, "Sumit", 32, "IT",  234234L));
		
		list.add(new Employee(43, "Neha", 29, "Finance", 34534L));
		list.add(new Employee(10, "Mukesh", 40, "Finance", 656456L));
		list.add(new Employee(7, "Manish", 55, "Finance", 2345L));
		list.add(new Employee(34, "Sorav", 35, "Finance", 123123L));
		list.add(new Employee(26, "Ankit", 40, "Finance", 556456L));
		
		list.add(new Employee(43, "Ashok", 35, "Marking", 324503L));
		list.add(new Employee(76, "Ramu", 42, "Marking", 4564564L));
		list.add(new Employee(3, "Nitin", 48, "Marking", 33423L));
		list.add(new Employee(53, "Arun", 35, "Marking", 544503L));
		
//		filer group by department and salary > 40000L and name start with "A" group by age 
/*		
		Map<Integer, List<Employee>> map = list.stream().filter(e -> e.getName().startsWith("A") &&
				e.getSalary() > 40000L).
				collect(Collectors.groupingBy(Employee :: getAge, Collectors.toList()));
		
		map.entrySet().forEach(e -> System.out.println(e.getKey() +" : "+e.getValue()));
		
		System.out.println("==========================================================================");	*/
		
// second highest salary
/*		
		List<Employee> orderBySalaryDes = list.stream().
				sorted(Comparator.comparingDouble(Employee :: getSalary).reversed()).
				collect(Collectors.toList());
		orderBySalaryDes.stream().forEach(e -> System.out.println(e));
		System.out.println("==========================================================================");	*/
/*		
		Optional<Employee> employee = list.stream().
				sorted(Comparator.comparingDouble(Employee :: getSalary).reversed()).
				limit(2).skip(1).findFirst();
		System.out.println(employee);
		System.out.println("=========================================================================="); */
		
//		Max Salary By Department
		Map<String, Optional<Employee>> maxSalaryByDepartment = list.stream().
				collect(Collectors.groupingBy(Employee :: getDepartmnt,
					Collectors.maxBy(Comparator.comparingDouble(Employee :: getSalary))));
		
		maxSalaryByDepartment.entrySet().forEach(e -> System.out.println(e.getKey() +" : " +e.getValue()));
	}
}