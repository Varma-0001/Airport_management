package com.example.airport_management_system.dto;

import com.example.airport_management_system.enums.FlightStatus;
import com.example.airport_management_system.enums.FlightType;

import java.time.LocalDateTime;

public record FlightResponse(
        String flightId,
        String flightNo,
        String country,
        String airline,
        String origin,
        String destination,
        LocalDateTime departureTime,
        LocalDateTime arrivalTime,
        FlightStatus status,
        String gateNo,
        FlightType flightType,
        String transitStop
) {
}
