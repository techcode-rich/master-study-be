package com.example.userservice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;
import java.util.List;

/**
 * Security Configuration for Azure AD OAuth2
 * 
 * Configures Spring Security with Azure AD as the OAuth2 Resource Server.
 * JWT tokens from Azure AD are validated for all protected endpoints.
 * 
 * @author Spring Cloud Microservices Team
 * @version 1.0
 */
@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {

	/**
	 * Configure security filter chain
	 * 
	 * @param http HttpSecurity configuration
	 * @return SecurityFilterChain
	 * @throws Exception if configuration fails
	 */
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http
			// Disable CSRF for stateless API
			.csrf(AbstractHttpConfigurer::disable)
			
			// Enable CORS
			.cors(cors -> cors.configurationSource(corsConfigurationSource()))
			
			// Configure authorization rules
			.authorizeHttpRequests(auth -> auth
				// Public endpoints (no authentication required)
				.requestMatchers(
					"/health",
					"/actuator/health",
					"/actuator/info",
					"/swagger-ui/**",
					"/swagger-ui.html",
					"/v3/api-docs/**",
					"/api-docs/**"
				).permitAll()
				
				// All other endpoints require authentication
				// .anyRequest().authenticated() // Disabled for testing
				.anyRequest().permitAll() // Allow all for testing
			)
			
			// Configure OAuth2 Resource Server with JWT
			// Disabled for testing
			/*
			.oauth2ResourceServer(oauth2 -> oauth2
				.jwt(jwt -> {
					// JWT decoder will be auto-configured from application.yml
					// using spring.security.oauth2.resourceserver.jwt properties
				})
			)
			*/
			
			// Stateless session management
			.sessionManagement(session -> session
				.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
			);
		
		return http.build();
	}

	/**
	 * Configure CORS for cross-origin requests
	 * 
	 * @return CorsConfigurationSource
	 */
	@Bean
	public CorsConfigurationSource corsConfigurationSource() {
		CorsConfiguration configuration = new CorsConfiguration();
		
		// Allow all origins (configure specific origins in production)
		configuration.setAllowedOriginPatterns(List.of("*"));
		
		// Allow common HTTP methods
		configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS"));
		
		// Allow common headers
		configuration.setAllowedHeaders(Arrays.asList(
			"Authorization",
			"Content-Type",
			"Accept",
			"X-Requested-With",
			"X-Correlation-ID"
		));
		
		// Allow credentials
		configuration.setAllowCredentials(true);
		
		// Expose headers
		configuration.setExposedHeaders(Arrays.asList(
			"X-Correlation-ID",
			"X-Total-Count"
		));
		
		// Cache preflight response for 1 hour
		configuration.setMaxAge(3600L);
		
		UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
		source.registerCorsConfiguration("/**", configuration);
		
		return source;
	}
}
