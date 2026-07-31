package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.example.demo.dto.EmployeeDto;
import com.example.demo.entity.Employee;
import com.example.demo.exception.EmployeeNotFound;
import com.example.demo.repo.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired
	EmployeeRepository employeeRepository; 
	
	@Override
	public Employee saveEmployee(EmployeeDto employeeDto) {
		
		Employee employee = new Employee();
		
		employee.setName(employeeDto.getName());
		employee.setSalary(employeeDto.getSalary());
		employee.setEmail(employeeDto.getEmail());
System.out.println(employeeDto.getName() +" : "+employeeDto.getSalary()+" : " +employeeDto.getEmail());		
		return employeeRepository.save(employee);
		
/*		if(employee.getName().isEmpty() || employee.getName().length() == 0) {
			throw new EmployeeNotFound("Input field is empty, please look into it.", HttpStatus.BAD_REQUEST);
		}
		
		return employeeRepository.save(employee);	*/
	}
	
	@Override
	public List<Employee> getEemployees() {
		
		List<Employee> employees = employeeRepository.findAll();
		
		if(employees.isEmpty()) {
			throw new EmployeeNotFound("Employees not found.", HttpStatus.NOT_FOUND);
		}
		
		return employees;
	}
	
	@Override
	public Employee getEemployee(int id) {
		
		Optional<Employee> emp = employeeRepository.findById(id);
		
		if(!emp.isPresent()) {
			throw new EmployeeNotFound("Employee not found with id : "+id, HttpStatus.NOT_FOUND);
		}
		
		return emp.get();
	}
	
	@Override
	public void deleteEmployeee(int id) {
		
		Optional<Employee> emp = employeeRepository.findById(id);
		
		if(!emp.isPresent()) {
			throw new EmployeeNotFound("Employee not found with id : "+id, HttpStatus.BAD_REQUEST);
		}
		
		employeeRepository.deleteById(id);
	}
}