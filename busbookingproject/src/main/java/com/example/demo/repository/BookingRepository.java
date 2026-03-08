package com.example.demo.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.dto.AdminBookingDto;
import com.example.demo.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    // ✅ USER – booking history
    List<Booking> findByEmail(String email);

    // ✅ DATE + SEAT check (RED BUS LOGIC)
    boolean existsByBusIdAndSeatNumberAndJourneyDate(
            Long busId,
            int seatNumber,
            LocalDate journeyDate
    );

    // ✅ ADMIN – BUS + DATE wise bookings
    @Query("""
    		SELECT new com.example.demo.dto.AdminBookingDto(
    		    b.email,
    		    b.passengerName,
    		    b.seatNumber,
    		    b.journeyDate,
    		    bus.source,
    		    bus.destination,
    		    bus.price
    		)
    		FROM Booking b
    		JOIN Bus bus ON b.busId = bus.id
    		WHERE b.busId = :busId
    		AND b.journeyDate = :date
    		""")
    		List<AdminBookingDto> findAdminBookings(
    		        @Param("busId") Long busId,
    		        @Param("date") LocalDate date
    		);
}