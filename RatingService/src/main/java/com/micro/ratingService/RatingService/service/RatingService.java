package com.micro.ratingService.RatingService.service;

import java.util.List;

import com.micro.ratingService.RatingService.models.Rating;

public interface RatingService {
	
	Rating createRating(Rating rating);
	
	List<Rating> getAllRating();
	
	Rating getSingleRating(String ratingId);
	
	//By userId
	List<Rating> getRatingByUserId(String userId);
	
	//By hotelID
	List<Rating> getRatingByHotelID(String hotelId);

}
