package com.hotel.HotelService.Services.Impl;

import com.hotel.HotelService.Entities.Hotel;
import com.hotel.HotelService.Exceptions.ResourceNotFoundException;
import com.hotel.HotelService.Repositories.HotelRepository;
import com.hotel.HotelService.Services.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class HotelServiceImpl implements HotelService {

    @Autowired
    private HotelRepository hotelRepository;

    @Override
    public Hotel create(Hotel hotel) {
        String randomID=UUID.randomUUID().toString();
        hotel.setId(randomID);
        return hotelRepository.save(hotel);
    }

    @Override
    public List<Hotel> getAllHotels() {
        return hotelRepository.findAll();
    }

    @Override
    public Hotel getHotel(String id) {
        return hotelRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Hotel with "+id+" not found"));
    }
}
