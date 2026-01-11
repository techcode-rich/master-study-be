package com.example.userservice.service;

import com.example.userservice.model.dto.UserRequest;
import com.example.userservice.model.dto.UserResponse;

import java.util.List;

/**
 * User Service Interface
 * 
 * Defines business logic operations for user management.
 * 
 * @author Spring Cloud Microservices Team
 * @version 1.0
 */
public interface UserService {

	/**
	 * Retrieve all users
	 * 
	 * @return List of all users
	 */
	List<UserResponse> getAllUsers();

	/**
	 * Retrieve a user by ID
	 * 
	 * @param id User ID
	 * @return User response
	 * @throws com.example.userservice.exception.UserNotFoundException if user not found
	 */
	UserResponse getUserById(Long id);

	/**
	 * Create a new user
	 * 
	 * @param request User creation request
	 * @return Created user response
	 */
	UserResponse createUser(UserRequest request);

	/**
	 * Update an existing user
	 * 
	 * @param id User ID
	 * @param request User update request
	 * @return Updated user response
	 * @throws com.example.userservice.exception.UserNotFoundException if user not found
	 */
	UserResponse updateUser(Long id, UserRequest request);

	/**
	 * Delete a user by ID
	 * 
	 * @param id User ID
	 * @throws com.example.userservice.exception.UserNotFoundException if user not found
	 */
	void deleteUser(Long id);
}
