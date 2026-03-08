package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
public class Seat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long busId;
    private Integer seatNumber;

    // ⚠️ keep field (legacy) but DO NOT use for availability
    private boolean booked;

    private String seatType;
    private String gender;

    // getters & setters
    public Long getId() { return id; }

    public Long getBusId() { return busId; }
    public void setBusId(Long busId) { this.busId = busId; }

    public Integer getSeatNumber() { return seatNumber; }
    public void setSeatNumber(Integer seatNumber) { this.seatNumber = seatNumber; }

    public boolean isBooked() { return booked; }
    public void setBooked(boolean booked) { this.booked = booked; }

    public String getSeatType() { return seatType; }
    public void setSeatType(String seatType) { this.seatType = seatType; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
}
