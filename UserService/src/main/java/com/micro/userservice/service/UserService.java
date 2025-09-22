package com.micro.userservice.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.micro.userservice.enities.User;

@Service
public interface UserService {
	
	//create new User
	User saveUSer(User user);
	
	
	//getAll Users
	List<User> getAllUsers();
	
	//single user 
	User getSingleUser(String userId);
	
	

}
