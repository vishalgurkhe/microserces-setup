package com.micro.userservice.exceptions;

public class ResourceNotFoundException extends RuntimeException {
	
	public ResourceNotFoundException() {
		super("Resource not foundon server");
	}

	public ResourceNotFoundException(String message) {
		super(message);
	}

}
