package com.hotelbooking.hotelservice.hotel.repository;

import com.hotelbooking.hotelservice.hotel.entity.HotelEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface HotelRepository extends JpaRepository<HotelEntity, String> {
}
