package com.hotelbooking.hotelservice.hotel.entity;

import com.hotelbooking.hotelservice.convertor.ArrayToStringConverter;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;


@Entity
@Table(name = "hotel_details")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class HotelEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "hotelid", length = 255)
    private String hotelId;

    @Column(name = "hotelname", length = 255)
    private String hotelName;

    @Column(name = "address", length = 1000)
    private String address;

    @Column(name = "location", length = 255)
    private String location;

    @Column(name = "contactnumber", length = 255)
    private String contactNumber;

    @Column(name = "description", length = 50000)
    private String description;

    @Column(name = "aminities")
    @Convert(converter = ArrayToStringConverter.class)
    private List<String> aminities;

    @Column(name = "totalrooms")
    private int totalRooms;

    @Column(name = "availablerooms")
    private int availableRooms;

    @Column(name = "price")
    private double price;


}
