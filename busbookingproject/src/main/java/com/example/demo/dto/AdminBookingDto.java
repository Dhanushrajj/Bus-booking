package com.example.demo.dto;

import java.time.LocalDate;

public class AdminBookingDto {

    private String email;
    private String passengerName;
    private int seatNumber;
    private LocalDate journeyDate;
    private String source;
    private String destination;
    private double price;

    public AdminBookingDto(
            String email,
            String passengerName,
            int seatNumber,
            LocalDate journeyDate,
            String source,
            String destination,
            double price
    ) {
        this.email = email;
        this.passengerName = passengerName;
        this.seatNumber = seatNumber;
        this.journeyDate = journeyDate;
        this.source = source;
        this.destination = destination;
        this.price = price;
    }

    // getters ONLY (setters not needed)
    public String getEmail() { return email; }
    public String getPassengerName() { return passengerName; }
    public int getSeatNumber() { return seatNumber; }
    public LocalDate getJourneyDate() { return journeyDate; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public double getPrice() { return price; }
}
