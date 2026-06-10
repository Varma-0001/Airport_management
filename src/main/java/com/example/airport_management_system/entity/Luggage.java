package com.example.airport_management_system.entity;

import com.example.airport_management_system.enums.LuggageStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "luggage")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Luggage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String tagNo;

    private String currentLocation;

    @Enumerated(EnumType.STRING)
    private LuggageStatus status;

    private LocalDateTime lastUpdated;

    @ManyToOne
    @JoinColumn(name = "ticket_id")
    private Ticket ticket;

    @PrePersist
    @PreUpdate
    public void updateTime() {
        lastUpdated = LocalDateTime.now();
    }
}
