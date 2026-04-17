package com.movie.ticket.booking.system.service.apis;

import com.movie.ticket.booking.system.service.dtos.BookingDto;
import com.movie.ticket.booking.system.service.dtos.ResponseDTO;
import com.movie.ticket.booking.system.service.sevices.BookingService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("bookings")
@Slf4j
public class BookingApi {

    @Autowired
    private BookingService bookingService;

    @PostMapping
    public ResponseEntity<ResponseDTO> createBooking(@Valid @RequestBody BookingDto bookingDto){
       log.info("Entered into Booking Api with JSON request" + bookingDto);
        ResponseDTO responseDTO =  this.bookingService.createBooking(bookingDto);
        return new ResponseEntity<ResponseDTO>(responseDTO, HttpStatus.CREATED);
    }
}

// Whole code flow
//Postman JSON
//   ↓
//BookingApi (Controller)
//   ↓
//BookingServiceIMPL (Service Layer)
//   ↓
//BookingDto → BookingEntity
//   ↓
//   BookingRepositiory.save()
//   ↓
//MySQL Database
//   ↓
//BookingEntity → BookingDto
//   ↓
//ResponseDTO
//   ↓
//Postman Response