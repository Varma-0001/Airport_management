package com.example.airport_management_system.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CustomerRequest(
        @NotBlank(message = "Full name is required")
        String fullName,

        @Email(message = "Invalid email format")
        @NotBlank(message = "Email is required")
        String email,

        @NotBlank(message = "Phone number is required")
        @Size(min = 10, message = "Phone number must have at least 10 characters")
        String phone,

        @NotBlank(message = "Passport number is required")
        String passportNo
) {
}
