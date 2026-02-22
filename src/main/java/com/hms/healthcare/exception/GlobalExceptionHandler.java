package com.hms.healthcare.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import io.jsonwebtoken.security.Keys;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(MethodArgumentNotValidException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public Map<String, Object> handleValidationExceptions(MethodArgumentNotValidException ex){
		Map<String, String> errors = new HashMap<String, String>();
		ex.getBindingResult().getFieldErrors().forEach(error -> {
			errors.put(error.getField(), error.getDefaultMessage());
		});
		return Map.of("errors", errors);
	}
	
	@ExceptionHandler(UsernameNotFoundException.class)
	@ResponseStatus(HttpStatus.UNAUTHORIZED)
	public Map<String, Object> handlerUsernameFoundException(UsernameNotFoundException ex){
		return Map.of("error", ex.getMessage());
	}
	
//	@ExceptionHandler(BadCredentialsException.class)
//	@ResponseStatus(HttpStatus.UNAUTHORIZED)
//	public Map<String, Object> handleBadCredentialsException(BadCredentialsException ex){
//		return Map.of("error", "Invalid Credentials");
//	}
	
	@ExceptionHandler(DataNotFoundException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public Map<String, Object> handleBadCredentialsException(DataNotFoundException ex){
		return Map.of("error", ex.getMessage());
	}

	@ExceptionHandler(HttpMessageNotReadableException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public Map<String, Object> handleDataNotFoundException(HttpMessageNotReadableException ex){
		return Map.of("error", "Enter Email and Password in correct format");
	}
	
	
	
	public Keys hmdShaKeyFor(byte[] decode) {
		// TODO Auto-generated method stub
		return null;
	}
	
}
