package com.example.airport_management_system.repository;

import com.example.airport_management_system.entity.EmergencyRequest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmergencyRepository extends JpaRepository<EmergencyRequest, Long> {
}
