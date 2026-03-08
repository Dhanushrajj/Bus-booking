package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Bus;
import com.example.demo.repository.BusRepository;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "http://localhost:5173")
public class AdminController {

    private final BusRepository busRepository;

    public AdminController(BusRepository busRepository) {
        this.busRepository = busRepository;
    }

    // ✅ GET ALL BUSES (Manage Buses page)
    @GetMapping("/buses")
    public List<Bus> getAllBuses() {
        return busRepository.findAll();
    }

    // ✅ ADD BUS
    @PostMapping("/bus")
    public Bus addBus(@RequestBody Bus bus) {
        // default seats = total seats
        bus.setAvailableSeats(bus.getTotalSeats());
        return busRepository.save(bus);
    }

    // ✅ UPDATE BUS
    @PutMapping("/bus/{id}")
    public Bus updateBus(@PathVariable Long id, @RequestBody Bus updatedBus) {

        Bus bus = busRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bus not found"));

        bus.setBusName(updatedBus.getBusName());
        bus.setSource(updatedBus.getSource());
        bus.setDestination(updatedBus.getDestination());
        bus.setPrice(updatedBus.getPrice());
        bus.setTotalSeats(updatedBus.getTotalSeats());
        bus.setAvailableSeats(updatedBus.getAvailableSeats());

        return busRepository.save(bus);
    }

    // ✅ DELETE BUS
    @DeleteMapping("/bus/{id}")
    public void deleteBus(@PathVariable Long id) {
        busRepository.deleteById(id);
    }
}
