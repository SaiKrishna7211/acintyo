package com.sai_acintyo.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpServletRequest;


@RestControllerAdvice
public class GlobalExceptionHandler {
	
	private static final Logger log = org.slf4j.LoggerFactory.getLogger(GlobalExceptionHandler.class);
	
	// Resource Not Found Exception
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ApiErrorResponse> handleResourceNotFound(ResourceNotFoundException ex, HttpServletRequest request){
		
		log.warn("Resource Not Found : {}",ex.getMessage());
		
		ApiErrorResponse response = new ApiErrorResponse(
												LocalDateTime.now(), 
												HttpStatus.NOT_FOUND.value(), 
												"Not Found", 
												ex.getMessage(), 
												request.getRequestURI(), 
												null);
		
		
		return new ResponseEntity<ApiErrorResponse>(response, HttpStatus.NOT_FOUND);
		
	}
	
	// Bad Request Exception
	@ExceptionHandler(BadRequestException.class)
	public ResponseEntity<ApiErrorResponse> handleBadRequestException(BadRequestException ex, HttpServletRequest request){
		
		log.warn("Inavlid Request : {}",ex.getMessage());
		
		ApiErrorResponse response = new ApiErrorResponse(
												LocalDateTime.now(), 
												HttpStatus.BAD_REQUEST.value(), 
												"Invalid Request", 
												ex.getMessage(), 
												request.getRequestURI(), 
												null);
		
		return new ResponseEntity<ApiErrorResponse>(response,HttpStatus.BAD_REQUEST);
	}
	
	// Duplicate Resource Exception
	@ExceptionHandler(DuplicateResourceException.class)
	public ResponseEntity<ApiErrorResponse> handleDuplicateResourceException(DuplicateResourceException ex, HttpServletRequest req){
		
		log.warn("Duplicate Resource : {}",ex.getMessage());
		
		ApiErrorResponse response = new ApiErrorResponse(
												LocalDateTime.now(),
												HttpStatus.CONFLICT.value(),
												"Confict",
												ex.getMessage(),
												req.getRequestURI(),
												null);
		
		return new ResponseEntity<ApiErrorResponse>(response,HttpStatus.CONFLICT);
	}
	
	// DTO Validation Exception
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiErrorResponse> handleValidationErrors(MethodArgumentNotValidException ex , HttpServletRequest req){
		
		Map<String, String> errors = new HashMap<>();
		
		ex.getBindingResult().getFieldErrors().forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));
		
		ApiErrorResponse response = new ApiErrorResponse(
												LocalDateTime.now(),
												HttpStatus.BAD_REQUEST.value(),
												"Validation Failed",
												"Please correct the invalid request fields",
												req.getRequestURI(),
												errors);
		
		log.warn("Request validation failed for : {}",req.getRequestURI());
		
		return new ResponseEntity<ApiErrorResponse>(response,HttpStatus.BAD_REQUEST);
	}
	
	// Database Constraints Exception
	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<ApiErrorResponse> handleDatabaseException(DataIntegrityViolationException ex, HttpServletRequest req){
		
		log.error("Database contraint violation at : {}",req.getRequestURI(),ex);
		
		ApiErrorResponse response = new ApiErrorResponse(
												LocalDateTime.now(),
												HttpStatus.CONFLICT.value(),
												"Database conflict",
												"The request conficts with existing database data",
												req.getRequestURI(),
												null);
		
		return new ResponseEntity<ApiErrorResponse>(response,HttpStatus.CONFLICT);
	}
	
	//Invalid JSON Exception
	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<ApiErrorResponse> hanldeInvalidJson(HttpMessageNotReadableException ex, HttpServletRequest req){
		
		log.warn("Inavlid JSON request at : {}",req.getRequestURI());
		
		ApiErrorResponse response = new ApiErrorResponse(
												LocalDateTime.now(),
												HttpStatus.BAD_REQUEST.value(),
												"Invalid Request Body",
												"Request body is missing or contains invalid JSON or data types",
												req.getRequestURI(),
												null);
		
		return new ResponseEntity<ApiErrorResponse>(response,HttpStatus.BAD_REQUEST);
	}
	
	// General Exception
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiErrorResponse> handleGeneralException(Exception ex , HttpServletRequest req){
		
		log.error("Unexpected exception occured at : {}",req.getRequestURI(),ex);
		
		ApiErrorResponse response = new ApiErrorResponse(
												LocalDateTime.now(),
												HttpStatus.INTERNAL_SERVER_ERROR.value(),
												"Internal Server Error",
												"An unexpected error occured. Please try again later",
												req.getRequestURI(),
												null);
		
		return new ResponseEntity<ApiErrorResponse>(response,HttpStatus.INTERNAL_SERVER_ERROR);
	}
}
