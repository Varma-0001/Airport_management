package com.example.airport_management_system.dto;

import com.example.airport_management_system.enums.PaymentStatus;
import com.example.airport_management_system.enums.TicketClass;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TicketResponse(
        Long ticketId,
        String passengerName,
        String passengerEmail,
        String flightId,
        String flightNo,
        String country,
        String destination,
        String seatNo,
        TicketClass ticketClass,
        BigDecimal price,
        PaymentStatus paymentStatus,
        String cardLast4,
        LocalDateTime bookedAt
) {
}
