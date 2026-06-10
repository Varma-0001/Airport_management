package com.example.airport_management_system.repository;

import com.example.airport_management_system.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket,Long> {
    List<Ticket> findByCustomerId(Long customerId);
}