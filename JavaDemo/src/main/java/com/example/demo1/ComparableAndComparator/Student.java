package com.example.demo1.ComparableAndComparator;

public class Student implements Comparable<Student> { 

	private int age;
	private String name;

	public Student(int age, String name) {
		this.age = age;
		this.name = name;
	}
	
	@Override
	public String toString() {

		return "Age : "+age +" , Name :"+name;
	}
	
	@Override
	public int compareTo(Student s) {
		
		if(this.age > s.age)
			return 1;
		else
			return -1;
	}
	
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
}