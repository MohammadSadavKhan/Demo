package com.example.customer.exception;

public class DuplicateMobileException extends RuntimeException {

	private static final long serialVersionUID = 2975040234383942373L;

	public DuplicateMobileException(String message) {
        super(message);
    }
}