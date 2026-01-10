package com.ev.backend.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;
import com.ev.backend.service.ChargerType;

import java.util.List;

@Entity
@Table(name = "stations")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Station {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    private String name;

    private double latitude;
    private double longitude;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StationStatus status;

    private double powerKw;
    private double pricePerKwh;

    // ================= CHARGER TYPES =================
    @ElementCollection(targetClass = ChargerType.class, fetch = FetchType.EAGER)
    @Enumerated(EnumType.STRING)
    @CollectionTable(
            name = "station_charger_types",
            joinColumns = @JoinColumn(name = "station_id")
    )
    @Column(name = "charger_type")
    private List<ChargerType> chargerTypes;

    // ================= RESERVATIONS =================
    // منع loop بالـ JSON
    @OneToMany(mappedBy = "station", fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Reservation> reservations;
}
