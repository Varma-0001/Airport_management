package com.example.airport_management_system.controller;

import com.example.airport_management_system.dto.AdminSummaryResponse;
import com.example.airport_management_system.dto.EmergencyResponse;
import com.example.airport_management_system.dto.FlightCreateRequest;
import com.example.airport_management_system.dto.FlightResponse;
import com.example.airport_management_system.dto.LostItemReplyRequest;
import com.example.airport_management_system.dto.LostItemResponse;
import com.example.airport_management_system.dto.TicketResponse;
import com.example.airport_management_system.service.AdminService;
import com.example.airport_management_system.service.EmergencyService;
import com.example.airport_management_system.service.FlightService;
import com.example.airport_management_system.service.LostItemService;
import com.example.airport_management_system.service.TicketService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final FlightService flightService;
    private final TicketService ticketService;
    private final LostItemService lostItemService;
    private final EmergencyService emergencyService;
    private final AdminService adminService;

    @PostMapping("/flights")
    public FlightResponse addFlight(@Valid @RequestBody FlightCreateRequest request) {
        return flightService.createFlight(request);
    }

    @GetMapping("/flights")
    public List<FlightResponse> getFlights() {
        return flightService.getAllFlights();
    }

    @GetMapping("/tickets")
    public List<TicketResponse> getTickets() {
        return ticketService.getAllTickets();
    }

    @GetMapping("/lost-items")
    public List<LostItemResponse> getLostItems() {
        return lostItemService.getAllReports();
    }

    @PutMapping("/lost-items/{id}/reply")
    public LostItemResponse replyLostItem(
            @PathVariable Long id,
            @Valid @RequestBody LostItemReplyRequest request
    ) {
        return lostItemService.replyToReport(id, request);
    }

    @GetMapping("/emergencies")
    public List<EmergencyResponse> getEmergencies() {
        return emergencyService.getAllEmergencies();
    }

    @GetMapping("/summary")
    public AdminSummaryResponse getSummary() {
        return adminService.getSummary();
    }
}