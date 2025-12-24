package com.hotelbooking.hotelservice.hotel.service;

import com.hotelbooking.hotelservice.hotel.dto.HotelDetailsDTO;

public interface HotelService {
    void createHotel(HotelDetailsDTO hotelDetailsDTO);

    void updateHotelDetails(HotelDetailsDTO hotelDetailsDTO);

    void updateAvailableRooms(String hotelId, int bookedRooms);
}
