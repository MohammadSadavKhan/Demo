package com.example.demo1.collection.list;

public class Student implements Comparable<Student> {

	private int id;
	private String name;
	private int age;
	
	public Student(int id, String name, int age) {
		this.id = id;
		this.name = name;
		this.age = age;
	}
	
	public String toString() {
		return "Id : "+id +" , Name :"+name +" , Age :"+age;
	}
	
	public int compareTo(Student s) {
		if(this.id < s.getId())
			return 1;
		else
			return -1;
	}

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
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
}