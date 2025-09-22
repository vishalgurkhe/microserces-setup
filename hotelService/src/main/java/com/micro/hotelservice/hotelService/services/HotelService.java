package com.micro.hotelservice.hotelService.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.micro.hotelservice.hotelService.entities.Hotel;

@Service
public interface HotelService {
	
	Hotel createHotel(Hotel hotel);
	
	List<Hotel> getAllHotel();
	
	Hotel getSingleHotel(String id);
}
