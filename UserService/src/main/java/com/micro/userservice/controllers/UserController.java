package com.micro.userservice.controllers;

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

import com.micro.userservice.enities.User;
import com.micro.userservice.service.UserService;



@RestController
@RequestMapping("/users")
public class UserController {
	
	
	private static final Logger logger = LoggerFactory.getLogger(UserController.class);

	@Autowired
	private UserService userService;
	@PostMapping("/createUser")
	public ResponseEntity<User> createUser(@RequestBody User user){
		logger.info("Inside create user on controller >> "+user.toString());
		User saveUser = this.userService.saveUSer(user);
		return new ResponseEntity<User>(saveUser,HttpStatus.CREATED);	
	}
	
	@GetMapping("/getUsers")
	public ResponseEntity<List<User>> getAllUser(){
		
		logger.info("Inside getall logger");
		List<User> allUsers = this.userService.getAllUsers();
		
		logger.info("Allusers >> "+allUsers.toString());
		return new ResponseEntity<List<User>>(allUsers,HttpStatus.OK);
	}
	
	@GetMapping("/getUser/{userId}")
	public ResponseEntity<User> getSingleUser(@PathVariable String userId){
		logger.info("Inside get single user in controller >>> userid -"+userId);
		User singleUser = this.userService.getSingleUser(userId);
		return new ResponseEntity<User>(singleUser,HttpStatus.OK);
	}
}
