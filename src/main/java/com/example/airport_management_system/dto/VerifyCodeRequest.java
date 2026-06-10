package com.example.airport_management_system.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record VerifyCodeRequest(
        @Email @NotBlank String email,

        @Pattern(regexp = "\\d{6}", message = "Code must be 6 digits")
        String code
) {
}
