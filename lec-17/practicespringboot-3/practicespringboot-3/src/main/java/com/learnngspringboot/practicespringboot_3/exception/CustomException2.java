package com.learnngspringboot.practicespringboot_3.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.BAD_REQUEST, reason = "invalid request passed")
//@ResponseStatus(HttpStatus.BAD_REQUEST)
public class CustomException2 extends RuntimeException {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public CustomException2(String message){
		super(message);
	}
	
}
