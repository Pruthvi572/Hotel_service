package com.hotelbooking.hotelservice.hotel.controller;

import com.hotelbooking.hotelservice.hotel.dto.HotelDetailsDTO;
import com.hotelbooking.hotelservice.hotel.entity.HotelEntity;
import com.hotelbooking.hotelservice.hotel.repository.HotelRepository;
import com.hotelbooking.hotelservice.hotel.service.HotelService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

import static com.hotelbooking.hotelservice.constants.EndpointConstants.*;

@RestController
@Slf4j
public class HotelController {


    private final HotelService hotelService;
    private final HotelRepository hotelRepository;

    @Autowired
    public HotelController(HotelService hotelService, HotelRepository hotelRepository) {
        this.hotelService = hotelService;
        this.hotelRepository = hotelRepository;
    }


    @PostMapping(HOTEL_DETAILS)
    public ResponseEntity<String> createHotel(@RequestBody HotelDetailsDTO hotelDetailsDTO) {
        log.info("saving Hotel Details");
        try {
            hotelService.createHotel(hotelDetailsDTO);
            return new ResponseEntity<>("Hotel Details Created Successfully", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    @PutMapping(HOTEL_DETAILS)
    public ResponseEntity<String> updateHotelDetails(@RequestBody HotelDetailsDTO hotelDetailsDTO) {
        log.info("Updating Hotel Details");
        try {
            hotelService.updateHotelDetails(hotelDetailsDTO);
            return new ResponseEntity<>("Hotel Details Updated Successfully", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping(HOTEL_DETAILS)
    public ResponseEntity<List<HotelEntity>> getHotelsList() {
        log.info("Getting Hotels List");
        try {
            List<HotelEntity> data = hotelRepository.findAll();
            return new ResponseEntity<>(data, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping(HOTEL_CHECK)
    public ResponseEntity<Integer> checkRoomsAvailability(@RequestParam String hotelId) {
        log.info("Getting Hotels List");
        try {
            Optional<HotelEntity> data = hotelRepository.findById(hotelId);
            if (data.isPresent()) {
                return new ResponseEntity<>(data.get().getAvailableRooms(), HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping(UPDATE_ROOMS)
    public ResponseEntity<String> updateAvailableRooms(@RequestParam String hotelId, @RequestParam int bookedRooms) {
        log.info("Updating Available Rooms");
        try {
            hotelService.updateAvailableRooms(hotelId, bookedRooms);
            return new ResponseEntity<>("Updated SucessFully", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

}
