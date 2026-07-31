package com.example.demo1.ZLogicalProgram;

import java.sql.Time;
import java.util.Objects;

public class Employee implements Comparable<Employee> {

	private int id;
	private String name;
	private int age;
	private String departmnt;
	private double salary;
	private Time logInTime;
	private Time logOutTime;

	public Employee(int id, String name, int age, String departmnt, double salary) {
		this.id = id;
		this.name = name;
		this.age = age;
		this.departmnt = departmnt;
		this.salary = salary;
	}
	
	public Employee(int id, String name, int age, String departmnt, double salary, Time logInTime) {
		this.id = id;
		this.name = name;
		this.age = age;
		this.departmnt = departmnt;
		this.salary = salary;
		this.logInTime = logInTime;
	}
	
	public Employee(int id, String name, int age, String departmnt, double salary, Time logInTime, Time logOutTime) {
		this.id = id;
		this.name = name;
		this.age = age;
		this.departmnt = departmnt;
		this.salary = salary;
		this.logInTime = logInTime;
		this.logOutTime = logOutTime;
	}
	
	public String toString() {
		return "Id : "+id +" , Name :"+name +" , Age :"+age + " , Departmnt : "+ departmnt +" , Salary : "+salary;
	}
	
	public int compareTo(Employee e) {
		
		if(e.id < this.id)
			return 1;
		else
			return -1;
	}
	
	@Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Employee)) return false;
        Employee that = (Employee) o;
        return id == that.id && Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name);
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
	public String getDepartmnt() {
		return departmnt;
	}
	public void setDepartmnt(String departmnt) {
		this.departmnt = departmnt;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public Time getLogInTime() {
		return logInTime;
	}
	public void setLogInTime(Time logInTime) {
		this.logInTime = logInTime;
	}
	public Time getLogOutTime() {
		return logOutTime;
	}
	public void setLogOutTime(Time logOutTime) {
		this.logOutTime = logOutTime;
	}
}