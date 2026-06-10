package com.example.airport_management_system.controller;

import com.example.airport_management_system.dto.FlightResponse;
import com.example.airport_management_system.service.FlightService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/public/flights")
@RequiredArgsConstructor
public class PublicFlightController {

    private final FlightService flightService;

    @GetMapping
    public List<FlightResponse> searchFlights(@RequestParam(required = false) String country) {
        if (country == null || country.isBlank()) {
            return flightService.getAllFlights();
        }

        return flightService.searchByCountry(country);
    }
}