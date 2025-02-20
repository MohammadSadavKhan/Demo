package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.Employee;

public interface EmployeeService {

	public Employee saveEmployee(Employee employee);
	
	public List<Employee> getEmployees();

	public Employee getEmployee(int id);
	
	public void deleteEmployeee(int id);
}