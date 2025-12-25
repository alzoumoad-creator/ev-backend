package com.ev.backend.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;


import java.util.List;

@Entity
@Table(name = "stations")
@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})

public class Station {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private double latitude;

    private double longitude;

    private String status; // AVAILABLE / RESERVED

    private double powerKw;

    private double pricePerKwh;

    // مثال: "AC,DC FAST,ULTRA"
    private String chargerTypes;

    // 🔴 مهم جدًا: كسر الـ infinite loop
    @OneToMany(mappedBy = "station")
    @JsonIgnore
    private List<Reservation> reservations;
}
