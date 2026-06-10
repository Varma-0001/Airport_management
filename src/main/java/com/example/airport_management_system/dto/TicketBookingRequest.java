package com.example.airport_management_system.dto;

import com.example.airport_management_system.enums.TicketClass;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record TicketBookingRequest(
        @NotNull Long userId,
        @NotBlank String flightId,
        @NotBlank String passengerName,
        @Email @NotBlank String passengerEmail,
        @NotBlank String seatNo,
        @NotNull TicketClass ticketClass,
        @Positive BigDecimal price,
        @NotBlank String cardHolder,
        @NotBlank String cardNumber,
        @NotBlank String expiryDate,
        @NotBlank String cvv
) {
}
