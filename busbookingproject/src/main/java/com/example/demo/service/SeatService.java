package com.example.demo.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.dto.SeatDto;
import com.example.demo.entity.Seat;
import com.example.demo.repository.BookingRepository;
import com.example.demo.repository.SeatRepository;

@Service
public class SeatService {

    private final SeatRepository seatRepository;
    private final BookingRepository bookingRepository;

    public SeatService(SeatRepository seatRepository,
                       BookingRepository bookingRepository) {
        this.seatRepository = seatRepository;
        this.bookingRepository = bookingRepository;
    }

    // ✅ CORE LOGIC
    public List<SeatDto> getSeats(Long busId, LocalDate journeyDate) {

        List<Seat> seats = seatRepository.findByBusId(busId);

        // 🔹 AUTO CREATE 30 SEATS
        if (seats.isEmpty()) {
            for (int i = 1; i <= 30; i++) {
                Seat s = new Seat();
                s.setBusId(busId);
                s.setSeatNumber(i);
                s.setSeatType(i <= 20 ? "SEATER" : "SLEEPER");
                s.setGender("ANY");
                seatRepository.save(s);
            }
            seats = seatRepository.findByBusId(busId);
        }

        List<SeatDto> result = new ArrayList<>();

        for (Seat seat : seats) {
            boolean booked =
                bookingRepository.existsByBusIdAndSeatNumberAndJourneyDate(
                    busId,
                    seat.getSeatNumber(),
                    journeyDate
                );

            result.add(new SeatDto(seat.getSeatNumber(), booked));
        }

        return result;
    }
}
