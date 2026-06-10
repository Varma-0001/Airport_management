package com.example.airport_management_system.dto;

import java.time.LocalDateTime;

public record CustomerResponse(
        Long id,
        String fullName,
        String email,
        String phone,
        String passportNo,
        LocalDateTime createdAt
) {
}
