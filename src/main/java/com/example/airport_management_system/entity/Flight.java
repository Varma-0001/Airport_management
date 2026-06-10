package com.example.airport_management_system.entity;

import com.example.airport_management_system.enums.FlightStatus;
import com.example.airport_management_system.enums.FlightType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "flights")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Flight {

    @Id
    private String flightId;

    private String flightNo;

    private String country;

    private String airline;

    private String origin;

    private String destination;

    private LocalDateTime departureTime;

    private LocalDateTime arrivalTime;

    @Enumerated(EnumType.STRING)
    private FlightStatus status;

    private String gateNo;

    @Enumerated(EnumType.STRING)
    private FlightType flightType;

    private String transitStop;
}
