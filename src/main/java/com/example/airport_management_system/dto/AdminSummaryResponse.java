package com.example.airport_management_system.dto;

public record AdminSummaryResponse(
        long totalUsers,
        long totalFlights,
        long totalTickets,
        long totalLostItemReports,
        long totalEmergencyMessages
) {
}
