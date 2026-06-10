package com.example.airport_management_system.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank String username,

        @Size(min = 6, message = "Password must contain at least 6 characters")
        String password,

        @Email(message = "Enter a valid email")
        @NotBlank String email
) {
}
