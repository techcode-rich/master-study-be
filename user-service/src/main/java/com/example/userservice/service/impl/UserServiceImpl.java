package com.example.userservice.service.impl;

import com.example.userservice.exception.UserNotFoundException;
import com.example.userservice.model.User;
import com.example.userservice.model.dto.UserRequest;
import com.example.userservice.model.dto.UserResponse;
import com.example.userservice.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

/**
 * User Service Implementation
 * 
 * Implements business logic for user management.
 * Uses in-memory storage (skeleton implementation without database).
 * 
 * @author Spring Cloud Microservices Team
 * @version 1.0
 */
@Slf4j
@Service
public class UserServiceImpl implements UserService {

	// In-memory storage (replace with database in production)
	private final Map<Long, User> userStore = new ConcurrentHashMap<>();
	private final AtomicLong idGenerator = new AtomicLong(1);

	public UserServiceImpl() {
		// Initialize with sample data
		initializeSampleData();
	}

	/**
	 * Initialize sample users for testing
	 */
	private void initializeSampleData() {
		createUser(UserRequest.builder()
			.username("admin")
			.email("admin@example.com")
			.firstName("Admin")
			.lastName("User")
			.phoneNumber("+1234567890")
			.role("ADMIN")
			.active(true)
			.build());

		createUser(UserRequest.builder()
			.username("john_doe")
			.email("john.doe@example.com")
			.firstName("John")
			.lastName("Doe")
			.phoneNumber("+1234567891")
			.role("USER")
			.active(true)
			.build());

		log.info("Initialized sample user data");
	}

	@Override
	public List<UserResponse> getAllUsers() {
		log.info("Fetching all users");
		return userStore.values().stream()
			.map(this::mapToResponse)
			.collect(Collectors.toList());
	}

	@Override
	public UserResponse getUserById(Long id) {
		log.info("Fetching user with ID: {}", id);
		User user = userStore.get(id);
		if (user == null) {
			throw new UserNotFoundException("User not found with ID: " + id);
		}
		return mapToResponse(user);
	}

	@Override
	public UserResponse createUser(UserRequest request) {
		log.info("Creating new user with username: {}", request.getUsername());
		
		Long id = idGenerator.getAndIncrement();
		LocalDateTime now = LocalDateTime.now();
		
		User user = User.builder()
			.id(id)
			.username(request.getUsername())
			.email(request.getEmail())
			.firstName(request.getFirstName())
			.lastName(request.getLastName())
			.phoneNumber(request.getPhoneNumber())
			.role(request.getRole() != null ? request.getRole() : "USER")
			.active(request.getActive() != null ? request.getActive() : true)
			.createdAt(now)
			.updatedAt(now)
			.build();
		
		userStore.put(id, user);
		log.info("User created successfully with ID: {}", id);
		
		return mapToResponse(user);
	}

	@Override
	public UserResponse updateUser(Long id, UserRequest request) {
		log.info("Updating user with ID: {}", id);
		
		User existingUser = userStore.get(id);
		if (existingUser == null) {
			throw new UserNotFoundException("User not found with ID: " + id);
		}
		
		User updatedUser = User.builder()
			.id(existingUser.getId())
			.username(request.getUsername())
			.email(request.getEmail())
			.firstName(request.getFirstName())
			.lastName(request.getLastName())
			.phoneNumber(request.getPhoneNumber())
			.role(request.getRole() != null ? request.getRole() : existingUser.getRole())
			.active(request.getActive() != null ? request.getActive() : existingUser.getActive())
			.createdAt(existingUser.getCreatedAt())
			.updatedAt(LocalDateTime.now())
			.build();
		
		userStore.put(id, updatedUser);
		log.info("User updated successfully with ID: {}", id);
		
		return mapToResponse(updatedUser);
	}

	@Override
	public void deleteUser(Long id) {
		log.info("Deleting user with ID: {}", id);
		
		User user = userStore.remove(id);
		if (user == null) {
			throw new UserNotFoundException("User not found with ID: " + id);
		}
		
		log.info("User deleted successfully with ID: {}", id);
	}

	/**
	 * Map User entity to UserResponse DTO
	 * 
	 * @param user User entity
	 * @return UserResponse DTO
	 */
	private UserResponse mapToResponse(User user) {
		return UserResponse.builder()
			.id(user.getId())
			.username(user.getUsername())
			.email(user.getEmail())
			.firstName(user.getFirstName())
			.lastName(user.getLastName())
			.phoneNumber(user.getPhoneNumber())
			.role(user.getRole())
			.active(user.getActive())
			.createdAt(user.getCreatedAt())
			.updatedAt(user.getUpdatedAt())
			.build();
	}
}
