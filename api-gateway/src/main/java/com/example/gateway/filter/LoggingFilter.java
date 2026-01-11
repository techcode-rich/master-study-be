package com.example.gateway.filter;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.UUID;

/**
 * Global Logging Filter for API Gateway
 * 
 * Logs all incoming requests and outgoing responses.
 * Adds correlation ID for distributed tracing.
 * 
 * @author Spring Cloud Microservices Team
 * @version 1.0
 */
@Slf4j
@Component
public class LoggingFilter implements GlobalFilter, Ordered {

	private static final String CORRELATION_ID_HEADER = "X-Correlation-ID";

	/**
	 * Filter method to log requests and responses
	 * 
	 * @param exchange ServerWebExchange containing request and response
	 * @param chain GatewayFilterChain to continue the filter chain
	 * @return Mono<Void> representing the completion of the filter
	 */
	@Override
	public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
		ServerHttpRequest request = exchange.getRequest();
		
		// Generate or retrieve correlation ID
		String correlationId = request.getHeaders().getFirst(CORRELATION_ID_HEADER);
		if (correlationId == null || correlationId.isEmpty()) {
			correlationId = UUID.randomUUID().toString();
		}
		
		final String effectiveCorrelationId = correlationId;

		// Add correlation ID to request
		ServerHttpRequest mutatedRequest = request.mutate()
			.header(CORRELATION_ID_HEADER, effectiveCorrelationId)
			.build();
		
		// Log incoming request
		log.info("Incoming Request: [{}] {} {} - Correlation-ID: {}", 
			request.getMethod(), 
			request.getURI().getPath(), 
			request.getURI().getQuery() != null ? "?" + request.getURI().getQuery() : "",
			effectiveCorrelationId);
		
		long startTime = System.currentTimeMillis();
		
		// Continue the filter chain and log response
		return chain.filter(exchange.mutate().request(mutatedRequest).build())
			.then(Mono.fromRunnable(() -> {
				ServerHttpResponse response = exchange.getResponse();
				long duration = System.currentTimeMillis() - startTime;
				
				// Add correlation ID to response
				response.getHeaders().add(CORRELATION_ID_HEADER, effectiveCorrelationId);
				
				// Log outgoing response
				log.info("Outgoing Response: [{}] {} - Status: {} - Duration: {}ms - Correlation-ID: {}", 
					request.getMethod(),
					request.getURI().getPath(),
					response.getStatusCode(),
					duration,
					effectiveCorrelationId);
			}));
	}

	/**
	 * Set filter order (higher values = lower priority)
	 * 
	 * @return order value
	 */
	@Override
	public int getOrder() {
		return Ordered.HIGHEST_PRECEDENCE;
	}
}
