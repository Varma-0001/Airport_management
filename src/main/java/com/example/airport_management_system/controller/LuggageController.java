package com.example.airport_management_system.controller;

import com.example.airport_management_system.dto.LuggageRequest;
import com.example.airport_management_system.dto.LuggageResponse;
import com.example.airport_management_system.enums.LuggageStatus;
import com.example.airport_management_system.service.LuggageService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/luggage")
@RequiredArgsConstructor
public class LuggageController {

    private final LuggageService luggageService;

    @PostMapping
    public LuggageResponse addLuggage(@Valid @RequestBody LuggageRequest request) {
        return luggageService.addLuggage(request);
    }

    @GetMapping
    public List<LuggageResponse> getAllLuggage() {
        return luggageService.getAllLuggage();
    }

    @GetMapping("/track/{tagNo}")
    public LuggageResponse trackByTagNo(@PathVariable String tagNo) {
        return luggageService.trackByTagNo(tagNo);
    }

    @PutMapping("/{id}/status")
    public LuggageResponse updateLuggageStatus(
            @PathVariable Long id,
            @RequestParam LuggageStatus status,
            @RequestParam String location
    ) {
        return luggageService.updateLuggageStatus(id, status, location);
    }
}
