package com.mock.exam.exception;

/**
 * Exception thrown when a requested entity cannot be found by its identifier.
 */
public class ResourceNotFoundException extends RuntimeException {

	public ResourceNotFoundException(String message) {
		super(message);
	}
}
