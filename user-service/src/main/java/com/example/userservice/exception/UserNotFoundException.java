package com.example.userservice.exception;

/**
 * User Not Found Exception
 * 
 * Thrown when a requested user is not found in the system.
 * 
 * @author Spring Cloud Microservices Team
 * @version 1.0
 */
public class UserNotFoundException extends RuntimeException {

	public UserNotFoundException(String message) {
		super(message);
	}

	public UserNotFoundException(String message, Throwable cause) {
		super(message, cause);
	}
}
