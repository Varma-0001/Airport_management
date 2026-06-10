package com.example.airport_management_system.controller;

import com.example.airport_management_system.dto.EmergencyCreateRequest;
import com.example.airport_management_system.dto.EmergencyResponse;
import com.example.airport_management_system.dto.LostItemCreateRequest;
import com.example.airport_management_system.dto.LostItemResponse;
import com.example.airport_management_system.dto.LuggageResponse;
import com.example.airport_management_system.dto.TicketBookingRequest;
import com.example.airport_management_system.dto.TicketResponse;
import com.example.airport_management_system.service.EmergencyService;
import com.example.airport_management_system.service.LostItemService;
import com.example.airport_management_system.service.LuggageService;
import com.example.airport_management_system.service.TicketService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserPortalController {

    private final TicketService ticketService;
    private final LuggageService luggageService;
    private final LostItemService lostItemService;
    private final EmergencyService emergencyService;

    @PostMapping("/tickets")
    public TicketResponse bookTicket(@Valid @RequestBody TicketBookingRequest request) {
        return ticketService.bookTicket(request);
    }

    @GetMapping("/tickets/{userId}")
    public List<TicketResponse> getUserTickets(@PathVariable Long userId) {
        return ticketService.getUserTickets(userId);
    }

    @GetMapping("/luggage/track")
    public List<LuggageResponse> trackLuggage(
            @RequestParam Long userId,
            @RequestParam String flightId,
            @RequestParam LocalDate departureDate
    ) {
        return luggageService.trackLuggage(userId, flightId, departureDate);
    }

    @PostMapping("/lost-items")
    public LostItemResponse createLostItem(@Valid @RequestBody LostItemCreateRequest request) {
        return lostItemService.createReport(request);
    }

    @GetMapping("/lost-items/{userId}")
    public List<LostItemResponse> getUserLostItems(@PathVariable Long userId) {
        return lostItemService.getUserReports(userId);
    }

    @PostMapping("/emergencies")
    public EmergencyResponse createEmergency(@Valid @RequestBody EmergencyCreateRequest request) {
        return emergencyService.createEmergency(request);
    }

    @GetMapping("/emergencies/{userId}")
    public List<EmergencyResponse> getUserEmergencies(@PathVariable Long userId) {
        return emergencyService.getUserEmergencies(userId);
    }
}