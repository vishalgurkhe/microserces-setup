package com.micro.userservice.service.impl;


import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.micro.userservice.enities.User;
import com.micro.userservice.exceptions.ResourceNotFoundException;
import com.micro.userservice.payloads.RatingASBO;
import com.micro.userservice.repos.UserRepository;
import com.micro.userservice.service.UserService;

@Service
public class UserServiceImpl implements UserService {

	private static final Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    RestTemplate restTemplate;

	/*
	 * UserServiceImpl(TpController tpController) { this.tpController =
	 * tpController; }
	 */

    @Override
    public User saveUSer(User user) {
        try {
        	logger.info("Inside crate user "+user.toString());
            return userRepository.save(user);
        } 
        catch (Exception e) {
        	logger.error("Exception occured >> "+e.toString());
            e.printStackTrace();
            return null; // Or throw a custom exception
        }
    }

    @Override
    public List<User> getAllUsers() {
        try {
        	logger.info("Insode get all users ");
            return userRepository.findAll();
            
        } catch (Exception e) {
        	System.out.println("EXception occured >>> "+e.toString());
            e.printStackTrace();
            return List.of(); // Return empty list on failure
        }
    }

    @Override
    public User getSingleUser(String userId) {
        try {
        	logger.info("Findig user details using id "+userId);
            User optionalUser = userRepository.findById(userId).orElseThrow(()->new ResourceNotFoundException("User with given id not found "));
           
         // 2. Make REST call to Rating service
         // In url we have mentioned the full url using localhost
            //String ratingServiceUrl = "http://localhost:8083/ratings/ratingByUser/" + userId;
            
            //here we are mentioning using service name registered on Eureka server(ServiceRegistry)
            String ratingServiceUrl = "http://RATINGSERVICE/ratings/ratingByUser/" + userId;
            
            
            
            ResponseEntity<List<RatingASBO>> ratingsList = this.restTemplate.exchange(ratingServiceUrl,
            		HttpMethod.GET,
            		null,
            		new ParameterizedTypeReference<List<RatingASBO>>() {});
            
            List<RatingASBO> ratings = ratingsList.getBody();
            logger.info("Rating List size is >> "+ratings.size());
            
            optionalUser.setRatings(ratings);
            logger.info("Response Send to the controller ");
            
            return optionalUser;
        } catch (Exception e) {
        	logger.error("Exception occured >> "+e.toString());
            e.printStackTrace();
            return null;
        }
    }
}

