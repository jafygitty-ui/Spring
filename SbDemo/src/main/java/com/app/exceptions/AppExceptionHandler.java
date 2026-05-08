package com.app.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class AppExceptionHandler {
    @ExceptionHandler(NullPointerException.class)
	public ResponseEntity<String> handleNullPointerException(NullPointerException e){
		
		return new ResponseEntity<String>("NULL VALUE NOT ALLOWED."+"PLEASE CHECK THE INPUT",HttpStatus.BAD_REQUEST);
		
	}
	
	
	
	
}
