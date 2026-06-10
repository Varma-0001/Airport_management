package com.example.airport_management_system.dto;

public record LoginResponse(
        Long userId,
        String username,
        String email,
        String role,
        String message
) {
}
