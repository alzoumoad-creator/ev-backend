package com.ev.backend.controller;

import com.ev.backend.service.StationRatingService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ratings")
@CrossOrigin
public class StationRatingController {

    private final StationRatingService service;

    public StationRatingController(StationRatingService service) {
        this.service = service;
    }

    // ⭐ تقييم / تعديل تقييم
    @PostMapping
    public void rate(
            @RequestParam Long userId,
            @RequestParam Long stationId,
            @RequestParam int value
    ) {
        service.rate(userId, stationId, value);
    }

    // ⭐ متوسط التقييم
    @GetMapping("/average/{stationId}")
    public double average(@PathVariable Long stationId) {
        return service.average(stationId);
    }
}
