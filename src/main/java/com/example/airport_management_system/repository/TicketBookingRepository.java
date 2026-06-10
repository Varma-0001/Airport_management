package com.example.airport_management_system.repository;

import com.example.airport_management_system.entity.TicketBooking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TicketBookingRepository extends JpaRepository<TicketBooking, Long> {
    List<TicketBooking> findByUserIdOrderByBookedAtDesc(Long userId);
}
