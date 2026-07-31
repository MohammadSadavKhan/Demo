package com.example.demo.advice;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.example.demo.exception.EmployeeNotFound;

//@RestControllerAdvice
public class MyControllerAdvice 	//	extends ResponseEntityExceptionHandler 
{
/*
	@ExceptionHandler(EmployeeNotFound.class)
	public ResponseEntity<String> handleEmptyInput(EmployeeNotFound employeeNotFound) {
		
		return new ResponseEntity<String>(employeeNotFound.getMessage() , employeeNotFound.getHttpStatus());
	}
	
	@Override
	protected ResponseEntity<Object> handleHttpRequestMethodNotSupported(HttpRequestMethodNotSupportedException ex,
			HttpHeaders headers, HttpStatus status, WebRequest request) {
		// TODO Auto-generated method stub
		return new ResponseEntity<Object>("Please change http method type." , HttpStatus.METHOD_NOT_ALLOWED);
	}
	*/
}