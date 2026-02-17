package com.hotel.HotelService.Services;

import com.hotel.HotelService.Entities.Hotel;

import java.util.List;

public interface HotelService {
    //create
    Hotel create(Hotel hotel);
    //getallHotels
    List<Hotel> getAllHotels();
    //get single hotel by id
    Hotel getHotel(String id);
}
