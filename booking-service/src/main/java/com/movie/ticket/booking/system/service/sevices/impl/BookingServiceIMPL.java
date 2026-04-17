package com.movie.ticket.booking.system.service.sevices.impl;

import com.movie.ticket.booking.system.service.Brocker.PaymentServiceBrocker;
import com.movie.ticket.booking.system.service.dtos.BookingDto;
import com.movie.ticket.booking.system.service.dtos.ResponseDTO;
import com.movie.ticket.booking.system.service.entity.BookingEntity;
import com.movie.ticket.booking.system.service.enums.BookingStatus;
import com.movie.ticket.booking.system.service.repositories.BookingRepositiory;
import com.movie.ticket.booking.system.service.sevices.BookingService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class BookingServiceIMPL implements BookingService {

    @Autowired
    private BookingRepositiory bookingRepositiory;

   @Autowired
   private PaymentServiceBrocker paymentServiceBrocker;

    @Override
    public ResponseDTO createBooking(BookingDto bookingDto) {

        log.info("Entered into BookingServiceImpl : " + bookingDto);

        BookingEntity bookingEntity = BookingEntity.builder()
                .userId(bookingDto.getUserId())
                .movieId(bookingDto.getMovieId())
                .bookingAmount(bookingDto.getBookingAmount())
                .bookingStatus(BookingStatus.PENDING)
                .showDate(bookingDto.getShowDate())
                .showTime(bookingDto.getShowTime())
                .seatsSelected(bookingDto.getSeatsSelected())
                .build();

        BookingEntity savedEntity = bookingRepositiory.save(bookingEntity);

        this.paymentServiceBrocker.createPayment()
        return ResponseDTO.builder()
                .bookingDto(BookingDto.builder()
                        .bookingId(savedEntity.getBookingId())
                        .userId(savedEntity.getUserId())
                        .movieId(savedEntity.getMovieId())
                        .bookingAmount(savedEntity.getBookingAmount())
                        .bookingStatus(savedEntity.getBookingStatus())
                        .showDate(savedEntity.getShowDate())
                        .showTime(savedEntity.getShowTime())
                        .seatsSelected(savedEntity.getSeatsSelected())
                        .build())
                .build();


    }
}
