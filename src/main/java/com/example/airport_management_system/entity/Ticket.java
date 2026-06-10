package com.example.airport_management_system.entity;

import com.example.airport_management_system.enums.TicketClass;
import com.example.airport_management_system.enums.TicketStatus;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "tickets")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String seatNo;

    @Enumerated(EnumType.STRING)
    private TicketClass ticketClass;

    private BigDecimal price;

    @Enumerated(EnumType.STRING)
    private TicketStatus bookingStatus;

    private LocalDateTime bookedAt;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "flight_id")
    private Flight flight;

    @PrePersist
    public void onCreate() {
        bookedAt = LocalDateTime.now();
        bookingStatus = TicketStatus.BOOKED;
    }
}
