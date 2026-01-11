package com.example.userservice.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * User Domain Model
 * 
 * Represents a user entity in the system.
 * This is a skeleton implementation without database persistence.
 * 
 * @author Spring Cloud Microservices Team
 * @version 1.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {

	/**
	 * Unique identifier for the user
	 */
	private Long id;

	/**
	 * Unique username for authentication
	 */
	private String username;

	/**
	 * User's email address
	 */
	private String email;

	/**
	 * User's first name
	 */
	private String firstName;

	/**
	 * User's last name
	 */
	private String lastName;

	/**
	 * User's phone number
	 */
	private String phoneNumber;

	/**
	 * User's role in the system
	 */
	private String role;

	/**
	 * Whether the user account is active
	 */
	private Boolean active;

	/**
	 * Timestamp when the user was created
	 */
	private LocalDateTime createdAt;

	/**
	 * Timestamp when the user was last updated
	 */
	private LocalDateTime updatedAt;
}
