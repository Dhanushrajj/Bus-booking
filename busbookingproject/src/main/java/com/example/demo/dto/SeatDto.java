package com.example.demo.dto;

public class SeatDto {

    private Integer seatNumber;
    private boolean booked;

    public SeatDto(Integer seatNumber, boolean booked) {
        this.seatNumber = seatNumber;
        this.booked = booked;
    }

    public Integer getSeatNumber() {
        return seatNumber;
    }

    public boolean isBooked() {
        return booked;
    }
}
