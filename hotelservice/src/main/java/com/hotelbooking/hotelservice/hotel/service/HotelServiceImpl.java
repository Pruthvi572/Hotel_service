package com.hotelbooking.hotelservice.hotel.service;


import com.hotelbooking.hotelservice.hotel.dto.HotelDetailsDTO;
import com.hotelbooking.hotelservice.hotel.entity.HotelEntity;
import com.hotelbooking.hotelservice.hotel.repository.HotelRepository;
import jakarta.persistence.EntityManager;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;

@Service
public class HotelServiceImpl implements HotelService {


    private final HotelRepository hotelRepository;
    private final EntityManager entityManager;

    @Autowired
    public HotelServiceImpl(HotelRepository hotelRepository, EntityManager entityManager) {
        this.hotelRepository = hotelRepository;
        this.entityManager = entityManager;
    }

    @Override
    @Transactional
    public void createHotel(HotelDetailsDTO hotelDetailsDTO) {
        HotelEntity hotel = new HotelEntity();
        BeanUtils.copyProperties(hotelDetailsDTO, hotel);
        hotelRepository.save(hotel);
    }

    @Override
    public void updateHotelDetails(HotelDetailsDTO hotelDetailsDTO) {
        Optional<HotelEntity> hotelEntity = hotelRepository.findById(hotelDetailsDTO.getHotelId());
        if (hotelEntity.isPresent()) {
            HotelEntity hotel = hotelEntity.get();
            hotel.setHotelName(hotelDetailsDTO.getHotelName());
            hotel.setAddress(hotel.getAddress());
            hotel.setAminities(hotelDetailsDTO.getAminities());
            hotel.setDescription(hotelDetailsDTO.getDescription());
            hotel.setLocation(hotelDetailsDTO.getLocation());
            hotel.setContactNumber(hotelDetailsDTO.getContactNumber());
            hotel.setTotalRooms(hotel.getTotalRooms());
            hotel.setAvailableRooms(hotel.getAvailableRooms());
            hotel.setPrice(hotel.getPrice());
            hotel.setDescription(hotelDetailsDTO.getDescription());
            hotelRepository.save(hotel);
        }
    }

    @Override
    public void updateAvailableRooms(String hotelId, int bookedRooms) {
        Optional<HotelEntity> data = hotelRepository.findById(hotelId);
        if (data.isPresent()) {
            HotelEntity hotel = data.get();
            hotel.setAvailableRooms(data.get().getAvailableRooms() - bookedRooms);
            hotelRepository.save(hotel);
        }
    }


}
