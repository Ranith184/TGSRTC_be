package com.tgsrtc.ticketing.service;

import com.tgsrtc.ticketing.entity.Ticket;
import com.tgsrtc.ticketing.repository.TicketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

import static java.util.Collections.sort;

@Service
public class TicketService {

    @Autowired
    private TicketRepository ticketRepository;

    public Ticket bookTicket(String route_number, String boarding, String destination, int distanceKm, int numTickets) {
        double fare = distanceKm * 5.0 * numTickets;

        LocalDateTime now = LocalDateTime.now();
        String ticketId = now.format(DateTimeFormatter.ofPattern("ddMMyyyyHHmmss"));

        Ticket ticket = Ticket.builder()
                .ticketId(ticketId)
                .routeNumber(route_number)
                .boarding(boarding)
                .destination(destination)
                .distanceKm(distanceKm)
                .numTickets(numTickets)
                .fareTotal(fare)
                .bookingTime(now)
                .validUntil(now.plusHours(2))
                .build();



        return ticketRepository.save(ticket);
    }
}
