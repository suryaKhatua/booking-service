package com.movie.ticket.booking.system.service.dtos;

import com.movie.ticket.booking.system.service.enums.BookingStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Validated
@Builder
public class BookingDto {
    private UUID bookingId;
    @NotBlank(message = "please user is mandatory")
    private String userId;
    @NotNull(message = "please movie id mandatory ")
    @Positive(message = "please provide a valid movie id")
    private Integer movieId;
    @NotNull(message = "You need to select Atleast one seat to create a booking")
    private List<String> seatsSelected;
    @NotNull(message = "please provide show date")
    private LocalDate showDate;
    @NotNull(message = "please provide show time")
    private LocalTime showTime;
    @NotNull(message = "please Booking amound mandatory ")
    @Positive(message = "Booking Amount must be positive value")
    private double bookingAmount;
    private BookingStatus  bookingStatus;
}
