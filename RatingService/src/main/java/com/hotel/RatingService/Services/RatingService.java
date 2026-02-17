package com.hotel.RatingService.Services;

import com.hotel.RatingService.Entities.Rating;

import java.util.List;

public interface RatingService {
    //create
    Rating create(Rating rating);
    //get all Ratings
    List<Rating> getRatings();
    //get Ratings by userId
    List<Rating> getRatingByUserId(String userId);
    //get Ratings by hotelId
    List<Rating> getRatingByHotelId(String hotelId);

}
