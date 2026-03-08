package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.demo.entity.Bus;

public interface BusRepository extends JpaRepository<Bus, Long> {

    // 🔍 SEARCH BUSES
    List<Bus> findBySourceIgnoreCaseAndDestinationIgnoreCase(
            String source,
            String destination
    );

    // ✅ REQUIRED FOR SOURCE DROPDOWN
    @Query("SELECT DISTINCT b.source FROM Bus b")
    List<String> findDistinctSources();

    // ✅ REQUIRED FOR DESTINATION DROPDOWN
    @Query("SELECT DISTINCT b.destination FROM Bus b")
    List<String> findDistinctDestinations();
}
