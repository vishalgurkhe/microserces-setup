package com.micro.hotelservice.hotelService.services.impl;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.micro.hotelservice.hotelService.controllers.HotelController;
import com.micro.hotelservice.hotelService.entities.Hotel;
import com.micro.hotelservice.hotelService.exceptions.ResourceNotFoundException;
import com.micro.hotelservice.hotelService.repos.HotelRepository;
import com.micro.hotelservice.hotelService.services.HotelService;

@Service
public class HotelServiceImpl implements HotelService {

	private static final Logger logger = LoggerFactory.getLogger(HotelServiceImpl.class);

	
	@Autowired
	private HotelRepository hotelRepository;

   
	@Override
	public Hotel createHotel(Hotel hotel) {
		// TODO Auto-generated method stub
		try {
			logger.info("Inside createhotel in serviceImpl >> "+hotel.toString());
			return this.hotelRepository.save(hotel);
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("Exception >>>"+e.toString());
			e.printStackTrace();
			return null;
		}
		
	}

	@Override
	public List<Hotel> getAllHotel() {
		// TODO Auto-generated method stub
		try {
			logger.info("Inside getAlll in service IMPL>> ");
			return this.hotelRepository.findAll();
		} catch (Exception e) {
			// TODO: handle exception
			logger.error("Exception occured >> "+e.toString());
			e.printStackTrace();
			return null;
		}
		
	}

	@Override
	public Hotel getSingleHotel(String id) {
		// TODO Auto-generated method stub
		try {
			logger.info("Inside singleHotelBY ID >> "+id);
			Hotel hotel = this.hotelRepository.findById(id)
				.orElseThrow(()->new ResourceNotFoundException("Hotel with id not found "));
			logger.info("Hotel >>> "+hotel.toString());
			return hotel;
		} catch (Exception e) {
			// TODO: handle exception
			logger.error("Exception occured >> "+e.toString());
			e.printStackTrace();
			return null;
		}
		
	}

}
