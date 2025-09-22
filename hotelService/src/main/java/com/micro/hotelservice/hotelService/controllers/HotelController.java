package com.micro.hotelservice.hotelService.controllers;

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

import com.micro.hotelservice.hotelService.entities.Hotel;
import com.micro.hotelservice.hotelService.services.HotelService;

@RestController
@RequestMapping("/hotel")
public class HotelController {
	
	private static final Logger logger = LoggerFactory.getLogger(HotelController.class);
	
	@Autowired
	private HotelService hotelService;
	
	@PostMapping("/createHotel")
	public ResponseEntity<Hotel> createHotel(@RequestBody Hotel hotel){
		logger.info("Inside createHotel in HotelController >> "+hotel.toString());
		Hotel savedHotel = this.hotelService.createHotel(hotel);
		return new ResponseEntity<Hotel>(savedHotel,HttpStatus.CREATED);
	}
	
	@GetMapping("/getAllHotels")
	public ResponseEntity<List<Hotel>> getAllHotels(){
		logger.info("Inside getAlllHotels i HotelControler >");
		List<Hotel> allHotels = this.hotelService.getAllHotel();
		return new ResponseEntity<List<Hotel>>(allHotels,HttpStatus.OK);
	}
	
	@GetMapping("/getHotel/{id}")
	public ResponseEntity<Hotel> getHotel(@PathVariable String id){
		logger.info("Inside singlr hotel by id in Controller >> id - "+id);
		Hotel savedHotel = this.hotelService.getSingleHotel(id);
		return new ResponseEntity<Hotel>(savedHotel,HttpStatus.OK);
	}

}
