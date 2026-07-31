package com.example.demo1.ZLogicalProgram;

import java.util.Collections;
import java.util.List;

final class ImmutableEmployeeObject {

	private final String employeName;
	private final int age;
	private final double salary;
	private final List<Skills> skills;
	private final String department;
	
	public ImmutableEmployeeObject(String employeName, int age, double salary, List<Skills> skills, String department) {
		super();
		this.employeName = employeName;
		this.age = age;
		this.salary = salary;
		this.skills = skills;
		
//		this.skills = new ArrayList<>(skills);
		 
		this.department = department;
	}
	
	@Override
	public String toString() {
	
		return "EmployeName :"+ employeName +" , salary : "+ salary +" , Skills : "+skills +" ,  department : "+department;
	}

	public String getEmployeName() {
		return employeName;
	}

	public int getAge() {
		return age;
	}

	public double getSalary() {
		return salary;
	}

	public List<Skills> getSkills() {
//		return skills;
		return Collections.unmodifiableList(skills);
	}

	public String getDepartment() {
		return department;
	}
}