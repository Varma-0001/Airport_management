package com.example.airport_management_system.entity;

import com.example.airport_management_system.enums.LostItemStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "lost_items")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LostItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String itemName;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String foundLocation;

    private String ownerName;

    private String ownerPhone;

    @Enumerated(EnumType.STRING)
    private LostItemStatus status;

    private LocalDateTime reportedAt;

    @PrePersist
    public void onCreate() {
        reportedAt = LocalDateTime.now();
    }
}
