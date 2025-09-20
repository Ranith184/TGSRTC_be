package com.tgsrtc.ticketing.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Ticket {

    @Id
    private String ticketId;

    private String routeNumber;
    private String boarding;
    private String destination;
    private int distanceKm;
    private int numTickets;
    private double fareTotal;

    private LocalDateTime bookingTime;
    private LocalDateTime validUntil;
}
