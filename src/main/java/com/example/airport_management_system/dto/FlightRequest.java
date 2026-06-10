package com.example.airport_management_system.dto;

import com.example.airport_management_system.enums.FlightStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record FlightRequest(
        @NotBlank(message = "Flight number is required")
        String flightNo,

        @NotBlank(message = "Airline is required")
        String airline,

        @NotBlank(message = "Origin is required")
        String origin,

        @NotBlank(message = "Destination is required")
        String destination,

        @NotNull(message = "Departure time is required")
        LocalDateTime departureTime,

        @NotNull(message = "Arrival time is required")
        LocalDateTime arrivalTime,

        @NotNull(message = "Flight status is required")
        FlightStatus status,

        String gateNo
) {
}
