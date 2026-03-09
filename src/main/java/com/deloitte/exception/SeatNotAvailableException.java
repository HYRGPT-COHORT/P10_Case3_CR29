package com.deloitte.exception;

public class SeatNotAvailableException extends RuntimeException {
	public SeatNotAvailableException(String message) {
		super(message);
	}
}