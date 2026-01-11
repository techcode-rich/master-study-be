package com.example.userservice.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * User Request DTO
 * 
 * Data Transfer Object for creating and updating users.
 * Includes validation constraints for input data.
 * 
 * @author Spring Cloud Microservices Team
 * @version 1.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "User request payload for create and update operations")
public class UserRequest {

	@NotBlank(message = "Username is required")
	@Size(min = 3, max = 50, message = "Username must be between 3 and 50 characters")
	@Pattern(regexp = "^[a-zA-Z0-9_-]+$", message = "Username can only contain letters, numbers, underscores, and hyphens")
	@Schema(description = "Unique username", example = "john_doe")
	private String username;

	@NotBlank(message = "Email is required")
	@Email(message = "Email must be valid")
	@Schema(description = "User's email address", example = "john.doe@example.com")
	private String email;

	@NotBlank(message = "First name is required")
	@Size(min = 1, max = 50, message = "First name must be between 1 and 50 characters")
	@Schema(description = "User's first name", example = "John")
	private String firstName;

	@NotBlank(message = "Last name is required")
	@Size(min = 1, max = 50, message = "Last name must be between 1 and 50 characters")
	@Schema(description = "User's last name", example = "Doe")
	private String lastName;

	@Pattern(regexp = "^[+]?[0-9]{10,15}$", message = "Phone number must be valid")
	@Schema(description = "User's phone number", example = "+1234567890")
	private String phoneNumber;

	@Schema(description = "User's role in the system", example = "USER", allowableValues = {"USER", "ADMIN", "MODERATOR"})
	private String role;

	@Schema(description = "Whether the user account is active", example = "true")
	private Boolean active;
}
