package com.global_service.exceptions;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.global_service.util.ApiResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ApiResponse<Void>> handleResourceNotFound(ResourceNotFoundException ex){
		ApiResponse<Void> response = new ApiResponse<>(404, ex.getMessage(), LocalDateTime.now(), null);
		return new ResponseEntity(response, HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiResponse<Map<String, String>>> handleMethodArgument(MethodArgumentNotValidException ex) {
	    Map<String, String> errors = ex.getBindingResult().getFieldErrors().stream()
	            .collect(Collectors.toMap(
	                FieldError::getField,
	                FieldError::getDefaultMessage,
	                (existing, replacement) -> existing // keep first error if multiple
	            ));

	    ApiResponse<Map<String, String>> response = new ApiResponse<>(
	            400, "Validation Failed", LocalDateTime.now(), errors);

	    return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
	}

	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiResponse<Void>> handleGlobalException(Exception ex){
		ApiResponse<Void> response = new ApiResponse<>(500, "Internal Server Error", LocalDateTime.now(), null);
		return new ResponseEntity(response,HttpStatus.INTERNAL_SERVER_ERROR);
	}
}
