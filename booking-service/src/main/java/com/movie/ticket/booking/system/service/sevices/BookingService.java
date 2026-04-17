package com.movie.ticket.booking.system.service.sevices;

import com.movie.ticket.booking.system.service.dtos.BookingDto;
import com.movie.ticket.booking.system.service.dtos.ResponseDTO;

public interface BookingService {
    public ResponseDTO createBooking(BookingDto bookingDto);
}
