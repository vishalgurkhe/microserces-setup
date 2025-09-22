package com.micro.ratingService.RatingService.service.impl;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.micro.ratingService.RatingService.controllers.RatingController;
import com.micro.ratingService.RatingService.exceptions.ResourceNotFoundException;
import com.micro.ratingService.RatingService.models.Rating;
import com.micro.ratingService.RatingService.payloads.HotelASBO;
import com.micro.ratingService.RatingService.repos.RatingRepository;
import com.micro.ratingService.RatingService.service.RatingService;


@Service
public class RatingServiceImpl implements RatingService {
	
	private static final Logger logger = LoggerFactory.getLogger(RatingServiceImpl.class);
	
	@Autowired
	private RatingRepository ratingRepo;
	
	@Autowired
	private RestTemplate restTemplate;

	@Override
	public Rating createRating(Rating rating) {
		// TODO Auto-generated method stub
		logger.info("Inside rating service impl createRating() "+rating.toString());
		Rating save = this.ratingRepo.save(rating);
		
		return save;
	}

	@Override
	public List<Rating> getAllRating() {
		// TODO Auto-generated method stub
		logger.info("Inside RatingServiceImpl >> getAllRating()");
		List<Rating> allRatings = this.ratingRepo.findAll();
		logger.info("Allratings >> "+allRatings.toString());
		return allRatings;
	}

	@Override
	public Rating getSingleRating(String ratingId) {
		// TODO Auto-generated method stub
		logger.info("Inside RatingServiceImpl >> getSinglreRating()");
		Rating rating = this.ratingRepo.findById(ratingId)
			.orElseThrow(()-> new ResourceNotFoundException("Rating with given id not found"));
		logger.info("Rating >> "+rating.toString());
		
		
		
		
		// 2. Make REST call to Hotel Service
		// In url we have mentioned the full url using localhost
        String hotelServiceUrl = "http://localhost:8081/hotel/getHotel/" + rating.getHotelId();
        
        
        ResponseEntity<HotelASBO> ratingsList = this.restTemplate.exchange(hotelServiceUrl,
        		HttpMethod.GET,
        		null,
        		new ParameterizedTypeReference<HotelASBO>() {});
        
        HotelASBO hotelAsbo = ratingsList.getBody();
        rating.setHotel(hotelAsbo);
        
        logger.info("Rating >> "+rating.toString());
		
		return rating;
	}

	@Override
	public List<Rating> getRatingByUserId(String userId) {
		// TODO Auto-generated method stub
		logger.info("Inside RatingServiceImpl >> getRatingByUserID()");
		List<Rating> byUserId = this.ratingRepo.findByUserId(userId);
		logger.info("Ratings >> "+byUserId.toString());
		return byUserId;
	}

	@Override
	public List<Rating> getRatingByHotelID(String hotelId) {
		// TODO Auto-generated method stub
		logger.info("Inside RatingServiceImpl >> getRatingByHotelID()");
		List<Rating> byHotelId = this.ratingRepo.findByHotelId(hotelId);
		logger.info("Ratings .. >>"+byHotelId.toString());
		return byHotelId;
	}

}
