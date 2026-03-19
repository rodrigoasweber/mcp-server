package com.weber.mcp.adapter.in.mcp;

import java.time.Instant;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.weber.mcp.domain.exception.AdrNotFoundException;

@RestControllerAdvice
public class ApiExceptionHandler {

	@ExceptionHandler(AdrNotFoundException.class)
	public ResponseEntity<Map<String, Object>> handleAdrNotFound(AdrNotFoundException ex) {
		Map<String, Object> body = Map.of(
				"timestamp", Instant.now().toString(),
				"status", HttpStatus.NOT_FOUND.value(),
				"error", "Not Found",
				"message", ex.getMessage());

		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
	}

	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<Map<String, Object>> handleBadRequest(IllegalArgumentException ex) {
		Map<String, Object> body = Map.of(
				"timestamp", Instant.now().toString(),
				"status", HttpStatus.BAD_REQUEST.value(),
				"error", "Bad Request",
				"message", ex.getMessage());

		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
	}
}
