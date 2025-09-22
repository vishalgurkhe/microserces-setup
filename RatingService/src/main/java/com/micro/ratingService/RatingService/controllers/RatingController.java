package com.micro.ratingService.RatingService.controllers;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.micro.ratingService.RatingService.models.Rating;
import com.micro.ratingService.RatingService.service.RatingService;



@RestController
@RequestMapping("/ratings")
public class RatingController {

	
	private static final Logger logger = LoggerFactory.getLogger(RatingController.class);
	@Autowired
	private RatingService ratingService;
	
	@PostMapping("/create")
	public ResponseEntity<Rating> createRating(@RequestBody Rating rating){
		
		if (null == rating) {
			logger.info("request is null");
			
		}
		else {
			logger.info("Something else is there ");
		}
		logger.info("Inside RatingController createRating >> "+rating.toString());
		 Rating rating2 = this.ratingService.createRating(rating);
		 return new ResponseEntity<Rating>(rating2,HttpStatus.CREATED);
	}
	
	@GetMapping("/allRatings")
	public ResponseEntity<List<Rating>> getAllRatings(){
		logger.info("Inside allRating in RatingController");
		List<Rating> allRating = this.ratingService.getAllRating();
		return new ResponseEntity<List<Rating>>(allRating,HttpStatus.OK);
	}
	
	@GetMapping("/getSingleRating/{ratingId}")
	public ResponseEntity<Rating> getSingleRating(@PathVariable String ratingId){
		logger.info("Inside single rating in Controller >> ratingId -"+ratingId);
		Rating singleRating = this.ratingService.getSingleRating(ratingId);
		return new ResponseEntity<Rating>(singleRating,HttpStatus.OK);
	}
	
	@GetMapping("/ratingByUser/{userId}")
	public ResponseEntity<List<Rating>> getRatingByUser(@PathVariable String userId){
		logger.info("Inside ratingByUser in Controller >> userId -"+userId);
		List<Rating> ratingsByUserId = this.ratingService.getRatingByUserId(userId);
		return new ResponseEntity<List<Rating>>(ratingsByUserId,HttpStatus.OK);
	}
	
	@GetMapping("/ratingByHotel/{hotelId}")
	public ResponseEntity<List<Rating>> getRatingByHotel(@PathVariable String hotelId){
		logger.info("Inside ratingByHotel in Controller >> hotelID -"+hotelId);
		List<Rating> ratingsByUserId = this.ratingService.getRatingByHotelID(hotelId);
		return new ResponseEntity<List<Rating>>(ratingsByUserId,HttpStatus.OK);
	}
	
}
