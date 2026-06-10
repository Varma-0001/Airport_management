package com.example.airport_management_system.dto;

import com.example.airport_management_system.enums.LuggageStatus;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;

public record LuggageRequest (
        @NotBlank(message = "Tag number is required")
        String tagNo,

        @NotNull(message = "Ticket ID is required")
        Long ticketId,

        @NotBlank(message = "Current location is required")
        String currentLocation,

        @NotNull(message = "Luggage status is required")
        LuggageStatus status
){

}