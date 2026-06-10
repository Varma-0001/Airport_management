package com.example.airport_management_system.service;

import com.example.airport_management_system.dto.EmergencyCreateRequest;
import com.example.airport_management_system.dto.EmergencyResponse;
import com.example.airport_management_system.entity.AppUser;
import com.example.airport_management_system.entity.EmergencyMessage;
import com.example.airport_management_system.enums.EmergencyStatus;
import com.example.airport_management_system.exception.ResourceNotFoundException;
import com.example.airport_management_system.repository.AppUserRepository;
import com.example.airport_management_system.repository.EmergencyMessageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmergencyService {

    private final EmergencyMessageRepository emergencyRepository;
    private final AppUserRepository userRepository;

    public EmergencyResponse createEmergency(EmergencyCreateRequest request) {
        AppUser user = userRepository.findById(request.userId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        EmergencyMessage message = EmergencyMessage.builder()
                .user(user)
                .fullName(request.fullName())
                .email(request.email())
                .phone(request.phone())
                .location(request.location())
                .message(request.message())
                .build();

        return mapToResponse(emergencyRepository.save(message));
    }

    public List<EmergencyResponse> getAllEmergencies() {
        return emergencyRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public List<EmergencyResponse> getUserEmergencies(Long userId) {
        return emergencyRepository.findByUserIdOrderByCreatedAtDesc(userId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public EmergencyResponse updateStatus(Long id, EmergencyStatus status) {
        EmergencyMessage message = emergencyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Emergency not found"));

        message.setStatus(status);

        return mapToResponse(emergencyRepository.save(message));
    }

    private EmergencyResponse mapToResponse(EmergencyMessage message) {
        return new EmergencyResponse(
                message.getId(),
                message.getFullName(),
                message.getEmail(),
                message.getPhone(),
                message.getLocation(),
                message.getMessage(),
                message.getStatus(),
                message.getCreatedAt()
        );
    }
}
