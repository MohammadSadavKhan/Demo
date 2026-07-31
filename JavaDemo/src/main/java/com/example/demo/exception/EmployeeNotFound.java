package com.example.demo.exception;

import org.springframework.http.HttpStatus;

public class EmployeeNotFound extends RuntimeException {

	private static final long serialVersionUID = 684532503836659186L;
	
	private String message;
	private HttpStatus httpStatus;

	public EmployeeNotFound(String msg, HttpStatus httpStatus) {
		super();
		this.message = msg;
		this.httpStatus = httpStatus;
	}

	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public HttpStatus getHttpStatus() {
		return httpStatus;
	}
	public void setHttpStatus(HttpStatus httpStatus) {
		this.httpStatus = httpStatus;
	}
}