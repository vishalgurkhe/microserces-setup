package com.micro.hotelservice.hotelService.exceptions;

public class ResourceNotFoundException extends RuntimeException {

	public ResourceNotFoundException() {
		super("Resource not foundon server");
	}

	public ResourceNotFoundException(String message) {
		super(message);
	}
	
}
