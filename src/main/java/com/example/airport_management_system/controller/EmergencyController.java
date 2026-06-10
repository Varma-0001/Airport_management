package com.example.airport_management_system.controller;

import com.example.airport_management_system.dto.EmergencyCreateRequest;
import com.example.airport_management_system.dto.EmergencyResponse;
import com.example.airport_management_system.enums.EmergencyStatus;
import com.example.airport_management_system.service.EmergencyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/emergencies")
@RequiredArgsConstructor
public class EmergencyController {

    private final EmergencyService emergencyService;

    @PostMapping
    public EmergencyResponse createEmergencyRequest(@Valid @RequestBody EmergencyCreateRequest request) {
        return emergencyService.createEmergency(request);
    }

    @GetMapping
    public List<EmergencyResponse> getAllEmergencyRequests() {
        return emergencyService.getAllEmergencies();
    }

    @PutMapping("/{id}/status")
    public EmergencyResponse updateStatus(
            @PathVariable Long id,
            @RequestParam EmergencyStatus status
    ) {
        return emergencyService.updateStatus(id, status);
    }
}
