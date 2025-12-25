package com.ev.backend.service;

import com.ev.backend.entity.Reservation;
import com.ev.backend.entity.Station;
import com.ev.backend.entity.User;
import com.ev.backend.repository.ReservationRepository;
import com.ev.backend.repository.StationRepository;
import com.ev.backend.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final StationRepository stationRepository;
    private final UserRepository userRepository;

    public ReservationService(
            ReservationRepository reservationRepository,
            StationRepository stationRepository,
            UserRepository userRepository
    ) {
        this.reservationRepository = reservationRepository;
        this.stationRepository = stationRepository;
        this.userRepository = userRepository;
    }

    /* ==================== حجز ==================== */
    @Transactional
    public Reservation reserveStation(Long userId, Long stationId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        reservationRepository
                .findFirstByUserIdAndStatus(userId, "ACTIVE")
                .ifPresent(r -> {
                    throw new RuntimeException("User already has an active reservation");
                });

        Station station = stationRepository.findById(stationId)
                .orElseThrow(() -> new RuntimeException("Station not found"));

        if (!"AVAILABLE".equals(station.getStatus())) {
            throw new RuntimeException("Station not available");
        }

        Reservation r = new Reservation();
        r.setUser(user);
        r.setStation(station);
        r.setStartTime(LocalDateTime.now());
        r.setEndTime(LocalDateTime.now().plusMinutes(2));
        r.setStatus("ACTIVE");

        station.setStatus("RESERVED");
        stationRepository.save(station);

        return reservationRepository.save(r);
    }

    /* ==================== إلغاء الحجز ==================== */
    @Transactional
    public void cancelReservationByUser(Long userId) {

        Reservation r = reservationRepository
                .findFirstByUserIdAndStatus(userId, "ACTIVE")
                .orElseThrow(() -> new RuntimeException("No active reservation"));

        // 🔴 جيب المحطة صراحة (حل الـ Lazy)
        Station station = stationRepository
                .findById(r.getStation().getId())
                .orElseThrow();

        station.setStatus("AVAILABLE");
        stationRepository.save(station);

        r.setStatus("CANCELED");
        reservationRepository.save(r);

    }

    /* ==================== الحجز النشط ==================== */
    @Transactional
    public Reservation getActiveReservation(Long userId) {

        Reservation r = reservationRepository
                .findFirstByUserIdAndStatus(userId, "ACTIVE")
                .orElse(null);

        if (r == null) return null;

        // 🔴 تنظيف فوري لو انتهى
        if (r.getEndTime().isBefore(LocalDateTime.now())) {

            Station station = stationRepository
                    .findById(r.getStation().getId())
                    .orElseThrow();

            station.setStatus("AVAILABLE");
            stationRepository.save(station);

            r.setStatus("EXPIRED"); // أو CANCELED
            reservationRepository.save(r);

            return null;
        }

        return r;
    }

    /* ==================== History ==================== */
    public List<Reservation> getUserHistory(Long userId) {
        return reservationRepository.findHistoryWithStation(userId);
    }


    /* ==================== تنظيف الحجوزات المنتهية (Scheduler) ==================== */
    @Transactional
    public void expireOldReservations() {

        List<Reservation> actives =
                reservationRepository.findAllByStatus("ACTIVE");

        LocalDateTime now = LocalDateTime.now();

        for (Reservation r : actives) {

            if (r.getEndTime().isBefore(now)) {

                // 🔴 أهم سطر: لا تستخدم r.getStation() مباشرة
                Station station = stationRepository
                        .findById(r.getStation().getId())
                        .orElseThrow();

                station.setStatus("AVAILABLE");
                stationRepository.save(station);

                r.setStatus("EXPIRED");
                reservationRepository.save(r);

            }
        }
    }
}
