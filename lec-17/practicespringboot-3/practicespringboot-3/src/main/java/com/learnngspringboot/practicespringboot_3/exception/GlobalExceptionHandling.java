package com.learnngspringboot.practicespringboot_3.exception;

import java.util.Date;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandling {
	
//	@ExceptionHandler(CustomException.class)
	public ResponseEntity<Object> handleCustomException(CustomException ex){
		ErrorResponse errorResponse = new ErrorResponse(new Date(), ex.getMessage() + " from global exception handler", 
				ex.getStatus().value());
		return new ResponseEntity<>(errorResponse, ex.getStatus());
	}
	
//	@ExceptionHandler(RuntimeException.class)
	public ResponseEntity<Object> handleCustomException2(RuntimeException ex){
		ErrorResponse errorResponse = new ErrorResponse(new Date(), ex.getMessage() + " from global exception handler "
				+ "runtime exception", 
				HttpStatus.INTERNAL_SERVER_ERROR.value());
		return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
}
