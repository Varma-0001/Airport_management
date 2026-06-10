package com.example.airport_management_system.controller;

import com.example.airport_management_system.dto.FlightCreateRequest;
import com.example.airport_management_system.dto.FlightResponse;
import com.example.airport_management_system.enums.FlightStatus;
import com.example.airport_management_system.service.FlightService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/flights")
@RequiredArgsConstructor
public class FlightController {

    private final FlightService flightService;

    @PostMapping
    public FlightResponse createFlight(@Valid @RequestBody FlightCreateRequest request) {
        return flightService.createFlight(request);
    }

    @GetMapping
    public List<FlightResponse> getAllFlights() {
        return flightService.getAllFlights();
    }

    @PutMapping("/{id}/status")
    public FlightResponse updateFlightStatus(
            @PathVariable String id,
            @RequestParam FlightStatus status,
            @RequestParam String gateNo
    ) {
        return flightService.updateFlightStatus(id, status, gateNo);
    }
}
