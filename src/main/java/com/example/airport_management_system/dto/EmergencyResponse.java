package com.example.airport_management_system.dto;

import com.example.airport_management_system.enums.EmergencyStatus;

import java.time.LocalDateTime;

public record EmergencyResponse(
        Long id,
        String fullName,
        String email,
        String phone,
        String location,
        String message,
        EmergencyStatus status,
        LocalDateTime createdAt
) {
}
