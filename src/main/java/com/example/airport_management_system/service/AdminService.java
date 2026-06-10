package com.example.airport_management_system.service;

import com.example.airport_management_system.dto.AdminSummaryResponse;
import com.example.airport_management_system.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final AppUserRepository userRepository;
    private final FlightRepository flightRepository;
    private final TicketBookingRepository ticketRepository;
    private final LostItemReportRepository lostItemRepository;
    private final EmergencyMessageRepository emergencyRepository;

    public AdminSummaryResponse getSummary() {
        return new AdminSummaryResponse(
                userRepository.count(),
                flightRepository.count(),
                ticketRepository.count(),
                lostItemRepository.count(),
                emergencyRepository.count()
        );
    }
}
