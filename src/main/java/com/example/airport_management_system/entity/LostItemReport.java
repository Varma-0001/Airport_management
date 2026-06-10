package com.example.airport_management_system.entity;

import com.example.airport_management_system.enums.InquiryStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "lost_item_reports")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LostItemReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate departureDate;

    private String fullName;

    private String email;

    @Column(columnDefinition = "TEXT")
    private String itemDescription;

    @Enumerated(EnumType.STRING)
    private InquiryStatus status;

    private Boolean itemAvailable;

    @Column(columnDefinition = "TEXT")
    private String adminReply;

    private LocalDateTime createdAt;

    private LocalDateTime repliedAt;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private AppUser user;

    @ManyToOne
    @JoinColumn(name = "flight_id")
    private Flight flight;

    @PrePersist
    public void onCreate() {
        createdAt = LocalDateTime.now();
        status = InquiryStatus.SUBMITTED;
    }
}
