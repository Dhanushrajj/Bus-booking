package com.example.demo.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.AdminBookingDto;
import com.example.demo.entity.Booking;
import com.example.demo.repository.BookingRepository;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "http://localhost:5173")
public class AdminBookingController {

    private final BookingRepository bookingRepository;

    public AdminBookingController(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    
    @GetMapping("/bookings")
    public List<AdminBookingDto> getBookings(
            @RequestParam Long busId,
            @RequestParam String date
    ) {
        LocalDate localDate = LocalDate.parse(date);
        return bookingRepository.findAdminBookings(busId, localDate);
    }
}