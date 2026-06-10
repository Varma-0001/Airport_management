package com.example.airport_management_system.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record LostItemCreateRequest(
        @NotNull Long userId,
        @NotBlank String flightId,
        @NotNull LocalDate departureDate,
        @NotBlank String fullName,
        @Email @NotBlank String email,
        @NotBlank String itemDescription
) {
}
