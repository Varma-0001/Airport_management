package com.example.airport_management_system.dto;

import com.example.airport_management_system.enums.FlightStatus;
import com.example.airport_management_system.enums.FlightType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record FlightCreateRequest(
        @NotBlank String flightNo,
        @NotBlank String country,
        @NotBlank String airline,
        @NotBlank String origin,
        @NotBlank String destination,
        @NotNull LocalDateTime departureTime,
        @NotNull LocalDateTime arrivalTime,
        @NotNull FlightStatus status,
        String gateNo,
        @NotNull FlightType flightType,
        String transitStop
) {
}
