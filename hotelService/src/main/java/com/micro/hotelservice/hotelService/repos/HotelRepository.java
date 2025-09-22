package com.micro.hotelservice.hotelService.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.micro.hotelservice.hotelService.entities.Hotel;

@Repository
public interface HotelRepository extends JpaRepository<Hotel, String> {

}
