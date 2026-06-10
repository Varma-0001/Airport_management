package com.example.airport_management_system.service;

import com.example.airport_management_system.dto.LuggageRequest;
import com.example.airport_management_system.dto.LuggageResponse;
import com.example.airport_management_system.entity.LuggageTracking;
import com.example.airport_management_system.entity.TicketBooking;
import com.example.airport_management_system.enums.LuggageStatus;
import com.example.airport_management_system.exception.ResourceNotFoundException;
import com.example.airport_management_system.repository.LuggageTrackingRepository;
import com.example.airport_management_system.repository.TicketBookingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LuggageService {

    private final LuggageTrackingRepository luggageRepository;
    private final TicketBookingRepository ticketRepository;

    public LuggageResponse addLuggage(LuggageRequest request) {
        TicketBooking ticket = ticketRepository.findById(request.ticketId())
                .orElseThrow(() -> new ResourceNotFoundException("Ticket not found"));

        LuggageTracking luggage = LuggageTracking.builder()
                .user(ticket.getUser())
                .flight(ticket.getFlight())
                .ticket(ticket)
                .departureDate(ticket.getFlight().getDepartureTime().toLocalDate())
                .tagNo(request.tagNo())
                .currentLocation(request.currentLocation())
                .status(request.status())
                .build();

        return mapToResponse(luggageRepository.save(luggage));
    }

    public List<LuggageResponse> getAllLuggage() {
        return luggageRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public LuggageResponse trackByTagNo(String tagNo) {
        return luggageRepository.findByTagNo(tagNo)
                .map(this::mapToResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Luggage not found"));
    }

    public LuggageResponse updateLuggageStatus(Long id, LuggageStatus status, String location) {
        LuggageTracking luggage = luggageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Luggage not found"));

        luggage.setStatus(status);
        luggage.setCurrentLocation(location);

        return mapToResponse(luggageRepository.save(luggage));
    }

    public List<LuggageResponse> trackLuggage(Long userId, String flightId, LocalDate departureDate) {
        return luggageRepository
                .findByUserIdAndFlightFlightIdAndDepartureDate(userId, flightId, departureDate)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private LuggageResponse mapToResponse(LuggageTracking luggage) {
        return new LuggageResponse(
                luggage.getId(),
                luggage.getFlight().getFlightId(),
                luggage.getFlight().getFlightNo(),
                luggage.getDepartureDate(),
                luggage.getTagNo(),
                luggage.getCurrentLocation(),
                luggage.getStatus(),
                luggage.getLastUpdated()
        );
    }
}
