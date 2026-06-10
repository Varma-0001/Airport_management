package com.example.airport_management_system.dto;

import com.example.airport_management_system.enums.LostItemStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record LostItemRequest(
        @NotBlank(message = "Item name is required")
        String itemName,

        String description,

        @NotBlank(message = "Found location is required")
        String foundLocation,

        String ownerName,

        String ownerPhone,

        @NotNull(message = "Status is required")
        LostItemStatus status
) {
}
