package com.example.airport_management_system.entity;

import com.example.airport_management_system.enums.PaymentStatus;
import com.example.airport_management_system.enums.TicketClass;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "ticket_bookings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TicketBooking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String passengerName;

    private String passengerEmail;

    private String seatNo;

    @Enumerated(EnumType.STRING)
    private TicketClass ticketClass;

    private BigDecimal price;

    @Enumerated(EnumType.STRING)
    private PaymentStatus paymentStatus;

    private String cardHolder;

    private String cardLast4;

    private LocalDateTime bookedAt;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private AppUser user;

    @ManyToOne
    @JoinColumn(name = "flight_id")
    private Flight flight;

    @PrePersist
    public void onCreate() {
        bookedAt = LocalDateTime.now();
        paymentStatus = PaymentStatus.PAID;
    }
}