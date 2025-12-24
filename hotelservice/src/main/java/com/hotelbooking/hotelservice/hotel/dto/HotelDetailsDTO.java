package com.hotelbooking.hotelservice.hotel.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class HotelDetailsDTO implements Serializable {


    private String hotelId;

    private String hotelName;

    private String address;

    private String location;

    private String contactNumber;

    private String description;

    private List<String> aminities;

    private int totalRooms;

    private int availableRooms;

    private double price;
}
