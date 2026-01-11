package com.example.userservice.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * User Response DTO
 * 
 * Data Transfer Object for user responses.
 * Excludes sensitive information from the response.
 * 
 * @author Spring Cloud Microservices Team
 * @version 1.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "User response payload")
public class UserResponse {

	@Schema(description = "Unique user identifier", example = "1")
	private Long id;

	@Schema(description = "Username", example = "john_doe")
	private String username;

	@Schema(description = "Email address", example = "john.doe@example.com")
	private String email;

	@Schema(description = "First name", example = "John")
	private String firstName;

	@Schema(description = "Last name", example = "Doe")
	private String lastName;

	@Schema(description = "Phone number", example = "+1234567890")
	private String phoneNumber;

	@Schema(description = "User role", example = "USER")
	private String role;

	@Schema(description = "Account active status", example = "true")
	private Boolean active;

	@Schema(description = "Creation timestamp", example = "2024-01-11T12:00:00")
	private LocalDateTime createdAt;

	@Schema(description = "Last update timestamp", example = "2024-01-11T12:00:00")
	private LocalDateTime updatedAt;
}
