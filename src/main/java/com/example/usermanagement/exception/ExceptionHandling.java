package com.example.usermanagement.exception;

import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ExceptionHandling{
	

	@ExceptionHandler(ResourceNotFound.class)
	public ResponseEntity<ErrorResponse> handleCountryNotFound(ResourceNotFound ex){
	 
		ErrorResponse response = new ErrorResponse();
		response.setMessage(ex.getMessage());
		response.setStatus(404);
		
		return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(EmailExistsException.class)
	public ResponseEntity<ErrorResponse> handleEmailExists(EmailExistsException ex){
		
		ErrorResponse errorResponse = new ErrorResponse();
		errorResponse.setStatus(409);
		errorResponse.setMessage(ex.getMessage());
		
		return new ResponseEntity<>(errorResponse, HttpStatus.CONFLICT);
		
}
	@ExceptionHandler(InvalidCredentialsException.class)
	public ResponseEntity<ErrorResponse> handleInvalidCredentials(InvalidCredentialsException ex){
		
		ErrorResponse response = new ErrorResponse();
		response.setStatus(401);
		response.setMessage(ex.getMessage());
		
		return new ResponseEntity<>(response, HttpStatus.UNAUTHORIZED);
	}
	
	@ExceptionHandler(MismatchPasswordException.class)
	public ResponseEntity<ErrorResponse> handleMismatchPassword(MismatchPasswordException ex){
		ErrorResponse response = new ErrorResponse();
		response.setStatus(400);
		response.setMessage(ex.getMessage());
		
		return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
	}
	
}
