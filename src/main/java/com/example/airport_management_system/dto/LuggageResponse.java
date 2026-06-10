package com.example.airport_management_system.dto;

import com.example.airport_management_system.enums.LuggageStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record LuggageResponse(
        Long id,
        String flightId,
        String flightNo,
        LocalDate departureDate,
        String tagNo,
        String currentLocation,
        LuggageStatus status,
        LocalDateTime lastUpdated
) {
}
