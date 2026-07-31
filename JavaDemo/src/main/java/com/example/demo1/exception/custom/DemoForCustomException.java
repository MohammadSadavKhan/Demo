package com.example.demo1.exception.custom;

class MyException extends Exception {
	
	private static final long serialVersionUID = 6643138354153573627L;

	public MyException(String mes) {
		super(mes);
	}
}

public class DemoForCustomException {

	public static void main(String[] args) {
		
		try {
			throw new MyException("This is a custom exception");
		}
		catch (MyException ex) {
			System.out.println("In catch :"+ex.getMessage());
		}
	}
}