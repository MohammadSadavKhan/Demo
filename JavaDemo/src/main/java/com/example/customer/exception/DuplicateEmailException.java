package com.example.customer.exception;

public class DuplicateEmailException extends RuntimeException {

	private static final long serialVersionUID = 2975040234383942373L;

	public DuplicateEmailException(String message) {
        super(message);
    }
}
