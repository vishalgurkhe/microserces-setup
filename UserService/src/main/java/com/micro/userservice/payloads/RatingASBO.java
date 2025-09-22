package com.micro.userservice.payloads;

import lombok.AllArgsConstructor;
import lombok.Data;


@Data
public class RatingASBO {
	
	private String ratingId;
	
	private String userId;
	
	private String hotelId;
	
	private int rating;
	
	private String feedback;

}
