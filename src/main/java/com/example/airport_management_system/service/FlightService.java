package com.example.airport_management_system.service;

import com.example.airport_management_system.dto.FlightCreateRequest;
import com.example.airport_management_system.dto.FlightResponse;
import com.example.airport_management_system.entity.Flight;
import com.example.airport_management_system.enums.FlightStatus;
import com.example.airport_management_system.exception.ResourceNotFoundException;
import com.example.airport_management_system.repository.FlightRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FlightService {

    private final FlightRepository flightRepository;

    public FlightResponse createFlight(FlightCreateRequest request) {
        String flightId = generateFlightId(request.country());

        Flight flight = Flight.builder()
                .flightId(flightId)
                .flightNo(request.flightNo())
                .country(request.country())
                .airline(request.airline())
                .origin(request.origin())
                .destination(request.destination())
                .departureTime(request.departureTime())
                .arrivalTime(request.arrivalTime())
                .status(request.status())
                .gateNo(request.gateNo())
                .flightType(request.flightType())
                .transitStop(request.transitStop())
                .build();

        return mapToResponse(flightRepository.save(flight));
    }

    public List<FlightResponse> getAllFlights() {
        return flightRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public List<FlightResponse> searchByCountry(String country) {
        return flightRepository.findByCountryContainingIgnoreCase(country)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public FlightResponse updateFlightStatus(String id, FlightStatus status, String gateNo) {
        Flight flight = flightRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Flight not found"));

        flight.setStatus(status);
        flight.setGateNo(gateNo);

        return mapToResponse(flightRepository.save(flight));
    }

    private String generateFlightId(String country) {
        String prefix = country.substring(0, 1).toUpperCase();

        return flightRepository.findTopByFlightIdStartingWithOrderByFlightIdDesc(prefix)
                .map(lastFlight -> {
                    String lastId = lastFlight.getFlightId();
                    int lastNumber = Integer.parseInt(lastId.substring(1));
                    return prefix + String.format("%03d", lastNumber + 1);
                })
                .orElse(prefix + "001");
    }

    private FlightResponse mapToResponse(Flight flight) {
        return new FlightResponse(
                flight.getFlightId(),
                flight.getFlightNo(),
                flight.getCountry(),
                flight.getAirline(),
                flight.getOrigin(),
                flight.getDestination(),
                flight.getDepartureTime(),
                flight.getArrivalTime(),
                flight.getStatus(),
                flight.getGateNo(),
                flight.getFlightType(),
                flight.getTransitStop()
        );
    }
}
