package com.example.airport_management_system.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record LostItemReplyRequest(
        @NotNull Boolean itemAvailable,
        @NotBlank String adminReply
) {
}