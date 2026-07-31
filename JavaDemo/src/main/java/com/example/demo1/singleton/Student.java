package com.example.demo1.singleton;

public class Student {

	private static Student student = null;
	
	private Student() {
//		super();
	}
	
/*	private Student(int id, String name, int salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}*/

	public static Student getInstance() {
		
		if(student == null)
			student = new Student();
	
		return student;
	}

/*	public static Student getInstance1(int id, String name, int salary) {
		
		if(student == null)
			student = new Student(id, name, salary);
		
		return student;
	} */
	
	private int id;
	private String name;
	private int salary;

	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
}