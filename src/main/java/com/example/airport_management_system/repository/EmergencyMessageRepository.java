package com.example.airport_management_system.repository;

import com.example.airport_management_system.entity.EmergencyMessage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmergencyMessageRepository extends JpaRepository<EmergencyMessage, Long> {
    List<EmergencyMessage> findByUserIdOrderByCreatedAtDesc(Long userId);
}
