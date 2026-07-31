package com.example.customer.dto;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;

public class CustomerRequest {

	@NotBlank(message = "Name is mandatory")
	private String name;
	
	@NotBlank(message = "Email is mandatory")
	@Email(message = "Invalid email format")
	private String email;
	
//	@Size(min = 10, max = 10, message = "Mobile number must be 10 digits")
	@Pattern(regexp = "^$|^[0-9]{10}$", message = "Mobile number must be exactly 10 digits")
	private String mobile;
	
	public String getName() {
	    return name;
	}
	
	public void setName(String name) {
	    this.name = name;
	}
	
	public String getEmail() {
	    return email;
	}
	
	public void setEmail(String email) {
	    this.email = email;
	}
	
	public String getMobile() {
	    return mobile;
	}
	
	public void setMobile(String mobile) {
	    this.mobile = mobile;
	}
}