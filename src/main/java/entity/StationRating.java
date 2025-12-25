package com.ev.backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "station_ratings",
        uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "station_id"}))
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StationRating {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "station_id", nullable = false)
    private Station station;

    @Column(nullable = false)
    private int rating; // 1..5
}
