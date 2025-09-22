package com.micro.ratingService.RatingService.repos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.micro.ratingService.RatingService.models.Rating;

@Repository
public interface RatingRepository extends JpaRepository<Rating, String> {
	
	//find by userId
	
	List<Rating> findByUserId(String userId);
	
	//find by hotel id
	List<Rating> findByHotelId(String hotelId);
	

}
