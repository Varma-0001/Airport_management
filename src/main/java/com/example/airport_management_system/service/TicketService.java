package com.example.airport_management_system.service;

import com.example.airport_management_system.dto.TicketBookingRequest;
import com.example.airport_management_system.dto.TicketResponse;
import com.example.airport_management_system.entity.*;
import com.example.airport_management_system.enums.LuggageStatus;
import com.example.airport_management_system.exception.ResourceNotFoundException;
import com.example.airport_management_system.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TicketService {

    private final TicketBookingRepository ticketRepository;
    private final AppUserRepository userRepository;
    private final FlightRepository flightRepository;
    private final LuggageTrackingRepository luggageRepository;

    public TicketResponse bookTicket(TicketBookingRequest request) {
        AppUser user = userRepository.findById(request.userId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Flight flight = flightRepository.findById(request.flightId())
                .orElseThrow(() -> new ResourceNotFoundException("Flight not found"));

        validateCard(request.cardNumber(), request.cvv());

        String last4 = request.cardNumber()
                .replaceAll("\\s+", "")
                .substring(request.cardNumber().replaceAll("\\s+", "").length() - 4);

        TicketBooking booking = TicketBooking.builder()
                .user(user)
                .flight(flight)
                .passengerName(request.passengerName())
                .passengerEmail(request.passengerEmail())
                .seatNo(request.seatNo())
                .ticketClass(request.ticketClass())
                .price(request.price())
                .cardHolder(request.cardHolder())
                .cardLast4(last4)
                .build();

        TicketBooking saved = ticketRepository.save(booking);

        LuggageTracking luggage = LuggageTracking.builder()
                .user(user)
                .flight(flight)
                .ticket(saved)
                .departureDate(flight.getDepartureTime().toLocalDate())
                .tagNo("BAG-" + saved.getId())
                .currentLocation("Airport Sorting Area")
                .status(LuggageStatus.TRANSFERRING)
                .build();

        luggageRepository.save(luggage);

        return mapToResponse(saved);
    }

    public List<TicketResponse> getUserTickets(Long userId) {
        return ticketRepository.findByUserIdOrderByBookedAtDesc(userId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public List<TicketResponse> getAllTickets() {
        return ticketRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private void validateCard(String cardNumber, String cvv) {
        String cleanCard = cardNumber.replaceAll("\\s+", "");

        if (!cleanCard.matches("\\d{12,19}")) {
            throw new IllegalArgumentException("Invalid card number");
        }

        if (!cvv.matches("\\d{3,4}")) {
            throw new IllegalArgumentException("Invalid CVV");
        }
    }

    private TicketResponse mapToResponse(TicketBooking booking) {
        return new TicketResponse(
                booking.getId(),
                booking.getPassengerName(),
                booking.getPassengerEmail(),
                booking.getFlight().getFlightId(),
                booking.getFlight().getFlightNo(),
                booking.getFlight().getCountry(),
                booking.getFlight().getDestination(),
                booking.getSeatNo(),
                booking.getTicketClass(),
                booking.getPrice(),
                booking.getPaymentStatus(),
                booking.getCardLast4(),
                booking.getBookedAt()
        );
    }
}
