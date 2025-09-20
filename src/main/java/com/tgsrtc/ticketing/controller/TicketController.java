package com.tgsrtc.ticketing.controller;

import com.tgsrtc.ticketing.entity.Ticket;
import com.tgsrtc.ticketing.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tickets")
@CrossOrigin
public class TicketController {

    @Autowired
    private TicketService ticketService;

    @PostMapping("/book")
    public Ticket bookTicket(@RequestBody TicketRequest request) {
        return ticketService.bookTicket(
                request.getRouteNumber(),
                request.getBoarding(),
                request.getDestination(),
                request.getDistanceKm(),
                request.getNumTickets()
        );
    }

    // DTO class inside controller or separate file
    public static class TicketRequest {
        private String routeNumber;
        private String boarding;
        private String destination;
        private int distanceKm;
        private int numTickets;

        // Getters & Setters
        public String getRouteNumber() { return routeNumber; }
        public void setRouteNumber(String routeNumber) { this.routeNumber = routeNumber; }

        public String getBoarding() { return boarding; }
        public void setBoarding(String boarding) { this.boarding = boarding; }

        public String getDestination() { return destination; }
        public void setDestination(String destination) { this.destination = destination; }

        public int getDistanceKm() { return distanceKm; }
        public void setDistanceKm(int distanceKm) { this.distanceKm = distanceKm; }

        public int getNumTickets() { return numTickets; }
        public void setNumTickets(int numTickets) { this.numTickets = numTickets; }
    }
}
