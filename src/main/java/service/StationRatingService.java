package com.ev.backend.service;

import com.ev.backend.entity.*;
import com.ev.backend.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StationRatingService {

    private final StationRatingRepository ratingRepo;
    private final UserRepository userRepo;
    private final StationRepository stationRepo;

    public StationRatingService(
            StationRatingRepository ratingRepo,
            UserRepository userRepo,
            StationRepository stationRepo
    ) {
        this.ratingRepo = ratingRepo;
        this.userRepo = userRepo;
        this.stationRepo = stationRepo;
    }

    @Transactional
    public void rate(Long userId, Long stationId, int value) {
        if (value < 1 || value > 5) {
            throw new RuntimeException("Rating must be between 1 and 5");
        }

        User user = userRepo.findById(userId).orElseThrow();
        Station station = stationRepo.findById(stationId).orElseThrow();

        StationRating rating = ratingRepo
                .findByUserIdAndStationId(userId, stationId)
                .orElse(new StationRating(null, user, station, value));

        rating.setRating(value);
        ratingRepo.save(rating);
    }

    public double average(Long stationId) {
        List<StationRating> ratings = ratingRepo.findAllByStationId(stationId);
        if (ratings.isEmpty()) return 0.0;

        return ratings.stream()
                .mapToInt(StationRating::getRating)
                .average()
                .orElse(0.0);
    }
}
