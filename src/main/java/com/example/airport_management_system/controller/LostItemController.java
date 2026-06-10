package com.example.airport_management_system.controller;

import com.example.airport_management_system.dto.LostItemCreateRequest;
import com.example.airport_management_system.dto.LostItemResponse;
import com.example.airport_management_system.service.LostItemService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lost-items")
@RequiredArgsConstructor
public class LostItemController {

    private final LostItemService lostItemService;

    @PostMapping
    public LostItemResponse addLostItem(@Valid @RequestBody LostItemCreateRequest request) {
        return lostItemService.createReport(request);
    }

    @GetMapping
    public List<LostItemResponse> getAllLostItems() {
        return lostItemService.getAllReports();
    }

    @GetMapping("/search")
    public List<LostItemResponse> searchLostItems(@RequestParam String keyword) {
        return lostItemService.searchReports(keyword);
    }
}
