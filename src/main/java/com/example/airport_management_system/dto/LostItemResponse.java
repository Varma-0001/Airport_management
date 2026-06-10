package com.example.airport_management_system.dto;

import com.example.airport_management_system.enums.InquiryStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record LostItemResponse(
        Long id,
        String flightId,
        LocalDate departureDate,
        String fullName,
        String email,
        String itemDescription,
        InquiryStatus status,
        Boolean itemAvailable,
        String adminReply,
        LocalDateTime createdAt,
        LocalDateTime repliedAt
) {
}
