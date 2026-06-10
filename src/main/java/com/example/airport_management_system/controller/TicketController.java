package com.example.airport_management_system.controller;

import com.example.airport_management_system.dto.TicketBookingRequest;
import com.example.airport_management_system.dto.TicketResponse;
import com.example.airport_management_system.service.TicketService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
public class TicketController {

    private final TicketService ticketService;

    @PostMapping
    public TicketResponse bookTicket(@Valid @RequestBody TicketBookingRequest request) {
        return ticketService.bookTicket(request);
    }

    @GetMapping
    public List<TicketResponse> getAllTickets() {
        return ticketService.getAllTickets();
    }

    @GetMapping("/customer/{customerId}")
    public List<TicketResponse> getTicketsByCustomer(@PathVariable Long customerId) {
        return ticketService.getUserTickets(customerId);
    }
}
