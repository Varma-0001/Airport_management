package com.example.airport_management_system.repository;

import com.example.airport_management_system.entity.LuggageTracking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface LuggageTrackingRepository extends JpaRepository<LuggageTracking, Long> {
    List<LuggageTracking> findByUserIdAndFlightFlightIdAndDepartureDate(
            Long userId,
            String flightId,
            LocalDate departureDate
    );

    Optional<LuggageTracking> findByTagNo(String tagNo);
}
