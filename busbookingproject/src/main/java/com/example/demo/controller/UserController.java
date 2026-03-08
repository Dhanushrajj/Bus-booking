package com.example.demo.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.SeatDto;
import com.example.demo.entity.Bus;
import com.example.demo.repository.BusRepository;
import com.example.demo.service.SeatService;

@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins = "http://localhost:5173")
public class UserController {

    private final BusRepository busRepository;
    private final SeatService seatService;

    // 🔹 Constructor updated (BusRepository + SeatService)
    public UserController(
            BusRepository busRepository,
            SeatService seatService) {

        this.busRepository = busRepository;
        this.seatService = seatService;
    }

    // ================= EXISTING APIs (UNCHANGED) =================

    // ✅ WORKING
    @GetMapping("/buses")
    public List<Bus> getAllBuses() {
        return busRepository.findAll();
    }

    // ✅ WORKING
    @GetMapping("/search")
    public List<Bus> searchBuses(
            @RequestParam String source,
            @RequestParam String destination
    ) {
        return busRepository
                .findBySourceIgnoreCaseAndDestinationIgnoreCase(
                        source.trim(),
                        destination.trim()
                );
    }

    // ✅ REQUIRED FOR DROPDOWN
    @GetMapping("/sources")
    public List<String> getSources() {
        return busRepository.findDistinctSources();
    }

    // ✅ REQUIRED FOR DROPDOWN
    @GetMapping("/destinations")
    public List<String> getDestinations() {
        return busRepository.findDistinctDestinations();
    }

    // ================= NEW API (STEP 8 – REQUIRED) =================

    // 🔥 DATE-WISE SEAT AVAILABILITY (REDBUS LOGIC)

}
