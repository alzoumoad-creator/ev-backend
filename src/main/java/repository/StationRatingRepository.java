package com.ev.backend.repository;

import com.ev.backend.entity.StationRating;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StationRatingRepository extends JpaRepository<StationRating, Long> {

    Optional<StationRating> findByUserIdAndStationId(Long userId, Long stationId);

    List<StationRating> findAllByStationId(Long stationId);
}
