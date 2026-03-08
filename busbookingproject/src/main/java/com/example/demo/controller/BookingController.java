package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.BookingRequest;
import com.example.demo.dto.BookingResponse;
import com.example.demo.entity.Booking;
import com.example.demo.service.BookingService;

@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins = "http://localhost:5173")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping("/book")
    public Booking bookBus(@RequestBody BookingRequest request) {
        return bookingService.bookBus(
                request.getBusId(),
                request.getEmail(),
                request.getPassengerName(),
                request.getAge(),
                request.getJourneyDate(),
                request.getMobileNumber(),
                request.getSeatNumber()
        );
    }

    @DeleteMapping("/cancel/{bookingId}")
    public String cancelBooking(@PathVariable Long bookingId) {
        bookingService.cancelBooking(bookingId);
        return "Booking cancelled successfully";
    }

    @GetMapping("/bookings/{email}")
    public List<BookingResponse> getBookings(@PathVariable String email) {
        return bookingService.getBookingsWithBusDetails(email);
    }
    @GetMapping("/bookings")
    public List<BookingResponse> getMyBookings(
            @RequestParam String email) {

        return bookingService.getBookingsWithBusDetails(email);
    }
}
