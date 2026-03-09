package com.deloitte.exception;

public class EmailAlreadyExists extends RuntimeException {
	public EmailAlreadyExists(String message) {
		super(message);
	}
}
