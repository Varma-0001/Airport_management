package com.example.airport_management_system.dto;

import com.example.airport_management_system.enums.TicketClass;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record TicketRequest(
        @NotNull(message = "Customer ID is required")
        Long customerId,

        @NotNull(message = "Flight ID is required")
        Long flightId,

        @NotNull(message = "Seat number is required")
        Long seatNo,

        @NotNull(message = "Ticket class is required")
        TicketClass ticketClass,

        @Positive(message = "Price must be greater than zero")
        BigDecimal price
){

}
