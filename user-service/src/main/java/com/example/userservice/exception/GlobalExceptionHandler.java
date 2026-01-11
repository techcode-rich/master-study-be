package com.example.userservice.exception;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Global Exception Handler
 * 
 * Centralized exception handling for all REST controllers.
 * Provides consistent error responses across the application.
 * 
 * @author Spring Cloud Microservices Team
 * @version 1.0
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

	/**
	 * Handle UserNotFoundException
	 * 
	 * @param ex UserNotFoundException
	 * @param request HttpServletRequest
	 * @return ResponseEntity with error details
	 */
	@ExceptionHandler(UserNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleUserNotFoundException(
			UserNotFoundException ex, 
			HttpServletRequest request) {
		
		log.error("User not found: {}", ex.getMessage());
		
		ErrorResponse errorResponse = ErrorResponse.builder()
			.timestamp(LocalDateTime.now())
			.status(HttpStatus.NOT_FOUND.value())
			.error("Not Found")
			.message(ex.getMessage())
			.path(request.getRequestURI())
			.build();
		
		return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
	}

	/**
	 * Handle validation errors
	 * 
	 * @param ex MethodArgumentNotValidException
	 * @param request HttpServletRequest
	 * @return ResponseEntity with validation error details
	 */
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ErrorResponse> handleValidationException(
			MethodArgumentNotValidException ex, 
			HttpServletRequest request) {
		
		log.error("Validation failed: {}", ex.getMessage());
		
		List<ErrorResponse.ValidationError> validationErrors = ex.getBindingResult()
			.getFieldErrors()
			.stream()
			.map(error -> ErrorResponse.ValidationError.builder()
				.field(error.getField())
				.message(error.getDefaultMessage())
				.build())
			.collect(Collectors.toList());
		
		ErrorResponse errorResponse = ErrorResponse.builder()
			.timestamp(LocalDateTime.now())
			.status(HttpStatus.BAD_REQUEST.value())
			.error("Validation Failed")
			.message("Invalid request data")
			.path(request.getRequestURI())
			.validationErrors(validationErrors)
			.build();
		
		return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
	}

	/**
	 * Handle all other exceptions
	 * 
	 * @param ex Exception
	 * @param request HttpServletRequest
	 * @return ResponseEntity with error details
	 */
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponse> handleGenericException(
			Exception ex, 
			HttpServletRequest request) {
		
		log.error("Unexpected error occurred: ", ex);
		
		ErrorResponse errorResponse = ErrorResponse.builder()
			.timestamp(LocalDateTime.now())
			.status(HttpStatus.INTERNAL_SERVER_ERROR.value())
			.error("Internal Server Error")
			.message("An unexpected error occurred")
			.path(request.getRequestURI())
			.build();
		
		return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
	}
}
