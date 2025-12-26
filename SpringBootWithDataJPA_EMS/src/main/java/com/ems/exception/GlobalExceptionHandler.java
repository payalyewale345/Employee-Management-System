package com.ems.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler 
{

	//this is for resource not found
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<String> handleNotFound(ResourceNotFoundException ex)//responsentity means it has full http response
	{
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
	}
	
	//this is for validation error
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<String> handleValidaton(MethodArgumentNotValidException ex)
	{
		String error = ex.getBindingResult().getFieldErrors().get(0).getDefaultMessage();
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
	}
	
	//this is for any other exception instead of this two
	@ExceptionHandler(Exception.class)
	public ResponseEntity<String> handleAll(Exception ex)
	{
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
	}
	
}
