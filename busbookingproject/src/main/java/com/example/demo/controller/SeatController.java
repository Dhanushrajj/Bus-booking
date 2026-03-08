package com.example.demo.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.SeatDto;
import com.example.demo.service.SeatService;

@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins = "http://localhost:5173")
public class SeatController {

    private final SeatService seatService;

    public SeatController(SeatService seatService) {
        this.seatService = seatService;
    }

    // ✅ DATE-WISE SEATS
    @GetMapping("/seats/{busId}")
    public List<SeatDto> getSeats(
            @PathVariable Long busId,
            @RequestParam String date
    ) {
        return seatService.getSeats(busId, LocalDate.parse(date));
    }
}
