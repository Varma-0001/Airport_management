package com.example.airport_management_system.service;

import com.example.airport_management_system.dto.*;
import com.example.airport_management_system.entity.*;
import com.example.airport_management_system.enums.InquiryStatus;
import com.example.airport_management_system.exception.ResourceNotFoundException;
import com.example.airport_management_system.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LostItemService {

    private final LostItemReportRepository lostItemRepository;
    private final AppUserRepository userRepository;
    private final FlightRepository flightRepository;
    private final EmailService emailService;

    public LostItemResponse createReport(LostItemCreateRequest request) {
        AppUser user = userRepository.findById(request.userId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Flight flight = flightRepository.findById(request.flightId())
                .orElseThrow(() -> new ResourceNotFoundException("Flight not found"));

        LostItemReport report = LostItemReport.builder()
                .user(user)
                .flight(flight)
                .departureDate(request.departureDate())
                .fullName(request.fullName())
                .email(request.email())
                .itemDescription(request.itemDescription())
                .build();

        return mapToResponse(lostItemRepository.save(report));
    }

    public List<LostItemResponse> getAllReports() {
        return lostItemRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public List<LostItemResponse> getUserReports(Long userId) {
        return lostItemRepository.findByUserIdOrderByCreatedAtDesc(userId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public List<LostItemResponse> searchReports(String keyword) {
        String search = keyword == null ? "" : keyword.trim().toLowerCase();

        return lostItemRepository.findAll()
                .stream()
                .filter(report -> search.isBlank()
                        || contains(report.getFullName(), search)
                        || contains(report.getEmail(), search)
                        || contains(report.getItemDescription(), search)
                        || contains(report.getFlight().getFlightId(), search))
                .map(this::mapToResponse)
                .toList();
    }

    public LostItemResponse replyToReport(Long id, LostItemReplyRequest request) {
        LostItemReport report = lostItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lost item report not found"));

        report.setItemAvailable(request.itemAvailable());
        report.setAdminReply(request.adminReply());
        report.setStatus(InquiryStatus.REPLIED);
        report.setRepliedAt(LocalDateTime.now());

        LostItemReport saved = lostItemRepository.save(report);

        emailService.sendLostItemReply(
                saved.getEmail(),
                request.adminReply(),
                request.itemAvailable()
        );

        return mapToResponse(saved);
    }

    private LostItemResponse mapToResponse(LostItemReport report) {
        return new LostItemResponse(
                report.getId(),
                report.getFlight().getFlightId(),
                report.getDepartureDate(),
                report.getFullName(),
                report.getEmail(),
                report.getItemDescription(),
                report.getStatus(),
                report.getItemAvailable(),
                report.getAdminReply(),
                report.getCreatedAt(),
                report.getRepliedAt()
        );
    }

    private boolean contains(String value, String search) {
        return value != null && value.toLowerCase().contains(search);
    }
}
