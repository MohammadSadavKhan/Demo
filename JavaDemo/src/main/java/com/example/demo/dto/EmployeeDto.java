package com.example.demo.dto;

import javax.validation.constraints.Email;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

public class EmployeeDto {

//	@NotBlank(message = "Name is mandatory")
//	@Size(min = 3, max = 20, message = "Name must be between 3 and 20 characters")	
	private String name;
	
//	@NotNull(message = "Salary is mandatory")
//	@Min(value = 1000, message = "Salary must be at least 1000")
//	@Max(value = 1000000, message = "Salary cannot exceed 1000000")
//	@Pattern(regexp = "^[0-9]+$", message = "Salary must contain only numbers")
	private int salary;
	
//	@NotBlank(message = "Email is mandatory")
//    @Email(message = "Invalid email format")
	private String email;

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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
}