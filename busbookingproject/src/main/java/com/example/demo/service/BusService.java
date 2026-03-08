package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;
import com.example.demo.entity.Bus;
import com.example.demo.repository.BusRepository;

@Service
public class BusService {

    private final BusRepository busRepository;

    public BusService(BusRepository busRepository) {
        this.busRepository = busRepository;
    }

    // ✅ ADD BUS (ADMIN)
    public Bus addBus(Bus bus) {

        // 🔥 DEFAULT 30 SEATS
        bus.setTotalSeats(30);
        bus.setAvailableSeats(30);

        return busRepository.save(bus);
    }


    public List<Bus> getAllBuses() {
        return busRepository.findAll();
    }


   

    // ✅ UPDATE BUS
    public Bus updateBus(Long id, Bus updatedBus) {

        Bus bus = busRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bus not found"));

        bus.setBusName(updatedBus.getBusName());
        bus.setSource(updatedBus.getSource());
        bus.setDestination(updatedBus.getDestination());
        bus.setPrice(updatedBus.getPrice());

        // ❌ DO NOT TOUCH SEATS

        return busRepository.save(bus);
    }

    // ❌ DELETE BUS
    public void deleteBus(Long id) {
        busRepository.deleteById(id);
    }
}
