package com.micro.ratingService.RatingService.payloads;

import org.springframework.http.HttpStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@ToString
@Builder
public class ApiResponse {
	
	private String message;
	
	private boolean success;
	
	private HttpStatus status;

}
