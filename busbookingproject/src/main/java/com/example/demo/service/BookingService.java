package com.example.demo.service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dto.BookingResponse;
import com.example.demo.entity.Booking;
import com.example.demo.entity.Bus;
import com.example.demo.repository.BookingRepository;
import com.example.demo.repository.BusRepository;

@Service
@Transactional
public class BookingService {

    private final BookingRepository bookingRepository;
    private final BusRepository busRepository;

    public BookingService(
            BookingRepository bookingRepository,
            BusRepository busRepository) {

        this.bookingRepository = bookingRepository;
        this.busRepository = busRepository;
    }

    // 🔴 EXISTING METHOD NAME KEPT
    public Booking bookBus(
            Long busId,
            String email,
            String passengerName,
            int age,
            String journeyDate,
            String mobileNumber,
            int seatNumber) {

        LocalDate date = LocalDate.parse(journeyDate);

        // 🔥 DATE-WISE CHECK (ONLY)
        boolean alreadyBooked =
            bookingRepository.existsByBusIdAndSeatNumberAndJourneyDate(
                busId, seatNumber, date
            );

        if (alreadyBooked) {
            throw new RuntimeException("Seat already booked for this date");
        }

        Bus bus = busRepository.findById(busId)
                .orElseThrow(() -> new RuntimeException("Bus not found"));

        bus.setAvailableSeats(bus.getAvailableSeats() - 1);
        busRepository.save(bus);

        Booking booking = new Booking();
        booking.setBusId(busId);
        booking.setEmail(email);
        booking.setPassengerName(passengerName);
        booking.setAge(age);
        booking.setJourneyDate(date);
        booking.setMobileNumber(mobileNumber);
        booking.setSeatNumber(seatNumber);
        booking.setSeatsBooked(1);

        return bookingRepository.save(booking);
    }

    // 🔴 EXISTING METHOD NAME KEPT
    public void cancelBooking(Long bookingId) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        bookingRepository.deleteById(bookingId);

        busRepository.findById(booking.getBusId())
                .ifPresent(bus -> {
                    bus.setAvailableSeats(bus.getAvailableSeats() + 1);
                    busRepository.save(bus);
                });
    }

 // ========================= BOOKING HISTORY =========================
    public List<BookingResponse> getBookingsWithBusDetails(String email) {

        return bookingRepository.findByEmail(email)
                .stream()
                .map(b -> {

                    BookingResponse res = new BookingResponse();

                    // 🔹 FROM BOOKING TABLE
                    res.setId(b.getId());
                    res.setPassengerName(b.getPassengerName());
                    res.setJourneyDate(b.getJourneyDate());
                    res.setSeatNumber(b.getSeatNumber());
                    res.setSeatsBooked(b.getSeatsBooked());

                    // 🔹 FROM BUS TABLE
                    Bus bus = busRepository.findById(b.getBusId()).orElse(null);
                    if (bus != null) {
                        res.setBusName(bus.getBusName());
                        res.setSource(bus.getSource());
                        res.setDestination(bus.getDestination());
                        res.setPrice(bus.getPrice());
                        res.setTotalAmount(bus.getPrice() * b.getSeatsBooked());
                    }

                    return res;
                })
                .collect(Collectors.toList());
    }

}
