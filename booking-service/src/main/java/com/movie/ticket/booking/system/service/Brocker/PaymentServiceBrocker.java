package com.movie.ticket.booking.system.service.Brocker;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "payment-service", url = "http://localhost:7771/payment")
public interface PaymentServiceBrocker {

    @GetMapping
    public String createPayment();

}
