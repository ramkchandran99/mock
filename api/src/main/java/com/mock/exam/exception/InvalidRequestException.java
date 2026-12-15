package com.mock.exam.exception;

/**
 * Exception thrown when an incoming authentication request fails input validation.
 */
public class InvalidRequestException extends RuntimeException {

	public InvalidRequestException(String message) {
		super(message);
	}
}
