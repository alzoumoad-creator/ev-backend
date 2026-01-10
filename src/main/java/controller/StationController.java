package com.ev.backend.controller;

import com.ev.backend.entity.Station;
import com.ev.backend.entity.StationStatus;
import com.ev.backend.repository.StationRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stations")
@CrossOrigin(origins = "*")
public class StationController {

    private final StationRepository stationRepository;

    public StationController(StationRepository stationRepository) {
        this.stationRepository = stationRepository;
    }

    // ===== GET all stations =====
    @GetMapping
    public List<Station> getAllStations() {
        return stationRepository.findAll();
    }

    // ===== GET station by id =====
    @GetMapping("/{id}")
    public Station getStationById(@PathVariable Long id) {
        return stationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Station not found"));
    }

    // ===== POST add new station =====
    @PostMapping
    public Station addStation(@RequestBody Station station) {
        // إذا ما انبعث status من الفرونت
        if (station.getStatus() == null) {
            station.setStatus(StationStatus.AVAILABLE); // ✅ صح
        }
        return stationRepository.save(station);
    }
}
