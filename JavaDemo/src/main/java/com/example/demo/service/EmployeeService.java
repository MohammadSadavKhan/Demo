package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.EmployeeDto;
import com.example.demo.entity.Employee;

public interface EmployeeService {

	public Employee saveEmployee(EmployeeDto employeeDto);
	
	public List<Employee> getEemployees();

	public Employee getEemployee(int id);
	
	public void deleteEmployeee(int id);
}