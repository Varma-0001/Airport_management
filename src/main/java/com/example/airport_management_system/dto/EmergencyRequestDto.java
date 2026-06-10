package com.example.airport_management_system.dto;

import jakarta.validation.constraints.NotBlank;

public record EmergencyRequestDto(
        @NotBlank(message = "Requester name is required")
        String requesterName,

        @NotBlank(message = "Phone number is required")
        String phone,

        @NotBlank(message = "Location is required")
        String location,

        @NotBlank(message = "Emergency message is required")
        String message
) {
}
