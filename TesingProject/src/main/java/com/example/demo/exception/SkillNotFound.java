package com.example.demo.exception;

import org.springframework.http.HttpStatus;

public class SkillNotFound extends RuntimeException {

	private String message;
	private HttpStatus httpStatus;
	
	public SkillNotFound(String mes, HttpStatus httpStatus) {
		super();
		
		this.message = mes;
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