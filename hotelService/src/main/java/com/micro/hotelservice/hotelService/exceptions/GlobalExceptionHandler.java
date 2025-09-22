package com.micro.hotelservice.hotelService.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.micro.hotelservice.hotelService.payloads.ApiResponse;



@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ApiResponse> handleResounceNotFoundException(ResourceNotFoundException e){
		
		  ApiResponse response = ApiResponse.builder() 
				  .message(e.getMessage())
				  .success(false) 
				  .status(HttpStatus.NOT_FOUND) 
				  .build();
		 
		return new ResponseEntity<ApiResponse>(response,HttpStatus.NOT_FOUND);
		
	}
	
}
