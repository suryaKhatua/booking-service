package com.movie.ticket.booking.system.service.repositories;

import com.movie.ticket.booking.system.service.entity.BookingEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.UUID;

public interface BookingRepositiory extends CrudRepository<BookingEntity, UUID> {

}
