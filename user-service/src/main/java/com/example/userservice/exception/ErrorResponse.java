package com.example.userservice.exception;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Error Response DTO
 * 
 * Standardized error response structure for API errors.
 * 
 * @author Spring Cloud Microservices Team
 * @version 1.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ErrorResponse {

	/**
	 * Timestamp when the error occurred
	 */
	private LocalDateTime timestamp;

	/**
	 * HTTP status code
	 */
	private int status;

	/**
	 * Error type/name
	 */
	private String error;

	/**
	 * Error message
	 */
	private String message;

	/**
	 * Request path where error occurred
	 */
	private String path;

	/**
	 * List of validation errors (for validation failures)
	 */
	private List<ValidationError> validationErrors;

	/**
	 * Validation Error Details
	 */
	@Data
	@Builder
	@NoArgsConstructor
	@AllArgsConstructor
	public static class ValidationError {
		private String field;
		private String message;
	}
}
