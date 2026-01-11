package com.example.userservice.controller;

import com.example.userservice.model.dto.UserRequest;
import com.example.userservice.model.dto.UserResponse;
import com.example.userservice.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * User REST Controller
 * 
 * Provides RESTful APIs for user management operations.
 * All endpoints are protected with Azure AD OAuth2 authentication.
 * 
 * @author Spring Cloud Microservices Team
 * @version 1.0
 */
@Slf4j
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Tag(name = "User Management", description = "APIs for managing users")
@SecurityRequirement(name = "bearer-jwt")
public class UserController {

	private final UserService userService;

	/**
	 * Get all users
	 * 
	 * @return List of all users
	 */
	@GetMapping
	@Operation(summary = "Get all users", description = "Retrieve a list of all users in the system")
	@ApiResponses(value = {
		@ApiResponse(responseCode = "200", description = "Successfully retrieved users",
			content = @Content(mediaType = "application/json", schema = @Schema(implementation = UserResponse.class))),
		@ApiResponse(responseCode = "401", description = "Unauthorized - Invalid or missing token"),
		@ApiResponse(responseCode = "403", description = "Forbidden - Insufficient permissions")
	})
	public ResponseEntity<List<UserResponse>> getAllUsers() {
		log.info("GET /api/users - Fetching all users");
		List<UserResponse> users = userService.getAllUsers();
		return ResponseEntity.ok(users);
	}

	/**
	 * Get user by ID
	 * 
	 * @param id User ID
	 * @return User details
	 */
	@GetMapping("/{id}")
	@Operation(summary = "Get user by ID", description = "Retrieve a specific user by their ID")
	@ApiResponses(value = {
		@ApiResponse(responseCode = "200", description = "Successfully retrieved user",
			content = @Content(mediaType = "application/json", schema = @Schema(implementation = UserResponse.class))),
		@ApiResponse(responseCode = "404", description = "User not found"),
		@ApiResponse(responseCode = "401", description = "Unauthorized - Invalid or missing token")
	})
	public ResponseEntity<UserResponse> getUserById(
			@Parameter(description = "User ID", required = true, example = "1")
			@PathVariable Long id) {
		log.info("GET /api/users/{} - Fetching user by ID", id);
		UserResponse user = userService.getUserById(id);
		return ResponseEntity.ok(user);
	}

	/**
	 * Create a new user
	 * 
	 * @param request User creation request
	 * @return Created user
	 */
	@PostMapping
	@Operation(summary = "Create new user", description = "Create a new user in the system")
	@ApiResponses(value = {
		@ApiResponse(responseCode = "201", description = "User created successfully",
			content = @Content(mediaType = "application/json", schema = @Schema(implementation = UserResponse.class))),
		@ApiResponse(responseCode = "400", description = "Invalid request data"),
		@ApiResponse(responseCode = "401", description = "Unauthorized - Invalid or missing token")
	})
	@PreAuthorize("hasAuthority('SCOPE_User.Write')")
	public ResponseEntity<UserResponse> createUser(
			@Parameter(description = "User creation request", required = true)
			@Valid @RequestBody UserRequest request) {
		log.info("POST /api/users - Creating new user: {}", request.getUsername());
		UserResponse createdUser = userService.createUser(request);
		return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
	}

	/**
	 * Update an existing user
	 * 
	 * @param id User ID
	 * @param request User update request
	 * @return Updated user
	 */
	@PutMapping("/{id}")
	@Operation(summary = "Update user", description = "Update an existing user's information")
	@ApiResponses(value = {
		@ApiResponse(responseCode = "200", description = "User updated successfully",
			content = @Content(mediaType = "application/json", schema = @Schema(implementation = UserResponse.class))),
		@ApiResponse(responseCode = "404", description = "User not found"),
		@ApiResponse(responseCode = "400", description = "Invalid request data"),
		@ApiResponse(responseCode = "401", description = "Unauthorized - Invalid or missing token")
	})
	@PreAuthorize("hasAuthority('SCOPE_User.Write')")
	public ResponseEntity<UserResponse> updateUser(
			@Parameter(description = "User ID", required = true, example = "1")
			@PathVariable Long id,
			@Parameter(description = "User update request", required = true)
			@Valid @RequestBody UserRequest request) {
		log.info("PUT /api/users/{} - Updating user", id);
		UserResponse updatedUser = userService.updateUser(id, request);
		return ResponseEntity.ok(updatedUser);
	}

	/**
	 * Delete a user
	 * 
	 * @param id User ID
	 * @return No content
	 */
	@DeleteMapping("/{id}")
	@Operation(summary = "Delete user", description = "Delete a user from the system")
	@ApiResponses(value = {
		@ApiResponse(responseCode = "204", description = "User deleted successfully"),
		@ApiResponse(responseCode = "404", description = "User not found"),
		@ApiResponse(responseCode = "401", description = "Unauthorized - Invalid or missing token")
	})
	@PreAuthorize("hasAuthority('SCOPE_User.Delete')")
	public ResponseEntity<Void> deleteUser(
			@Parameter(description = "User ID", required = true, example = "1")
			@PathVariable Long id) {
		log.info("DELETE /api/users/{} - Deleting user", id);
		userService.deleteUser(id);
		return ResponseEntity.noContent().build();
	}
}
