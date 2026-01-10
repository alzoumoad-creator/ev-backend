package com.ev.backend.service;

import com.ev.backend.entity.*;
import com.ev.backend.repository.ReservationRepository;
import com.ev.backend.repository.StationRepository;
import com.ev.backend.repository.UserRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ev.backend.service.ChargerType;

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

    /* ================= USER ================= */


    @Transactional
    public Reservation joinQueue(Long userId, Long stationId, ChargerType chargerType) {

        reservationRepository
                .findActiveReservation(
                        userId,
                        List.of(
                                ReservationStatus.QUEUED,
                                ReservationStatus.CHARGING,
                                ReservationStatus.AWAITING_PAYMENT
                        )
                )
                .ifPresent(r -> {
                    throw new RuntimeException("USER_HAS_ACTIVE_RESERVATION");
                });

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Station station = stationRepository.findById(stationId)
                .orElseThrow(() -> new RuntimeException("Station not found"));

        List<Reservation> queue =
                reservationRepository.findOperatorQueue(
                        stationId,
                        List.of(ReservationStatus.QUEUED)
                );

        Reservation r = new Reservation();
        r.setUser(user);
        r.setStation(station);
        r.setStatus(ReservationStatus.QUEUED);
        r.setChargerType(chargerType);

        r.setQueuePosition(queue.size() + 1);

        return reservationRepository.save(r);
    }

    public Reservation getActiveReservation(Long userId) {
        return reservationRepository
                .findActiveReservation(
                        userId,
                        List.of(
                                ReservationStatus.QUEUED,
                                ReservationStatus.CHARGING,
                                ReservationStatus.AWAITING_PAYMENT
                        )
                )
                .orElse(null);
    }

    @Transactional
    public void cancelQueue(Long userId) {

        Reservation r = reservationRepository
                .findActiveReservation(
                        userId,
                        List.of(
                                ReservationStatus.QUEUED,
                                ReservationStatus.CHARGING,
                                ReservationStatus.AWAITING_PAYMENT
                        )
                )
                .orElse(null);

        if (r == null) return;

        r.setStatus(ReservationStatus.CANCELED);
        r.setEndTime(LocalDateTime.now());
        r.setQueuePosition(null);

        reservationRepository.save(r);
    }

    /* ================= OPERATOR ================= */

    @Transactional
    public Reservation startCharging(Long stationId) {

        List<Reservation> queue =
                reservationRepository.findOperatorQueue(
                        stationId,
                        List.of(ReservationStatus.QUEUED)
                );

        if (queue.isEmpty()) {
            throw new RuntimeException("QUEUE_EMPTY");
        }

        Reservation next = queue.get(0);
        next.setStatus(ReservationStatus.CHARGING);
        next.setStartTime(LocalDateTime.now());
        next.setQueuePosition(null);

        return reservationRepository.save(next);
    }

    public List<Reservation> getAllForStation(Long stationId) {
        return reservationRepository.findOperatorQueue(
                stationId,
                List.of(
                        ReservationStatus.QUEUED,
                        ReservationStatus.CHARGING
                )
        );
    }

    public Reservation getCurrentCharging(Long stationId) {
        return reservationRepository.findOperatorQueue(
                        stationId,
                        List.of(ReservationStatus.CHARGING)
                )
                .stream()
                .findFirst()
                .orElse(null);
    }

    /* ================= 🔥 STOP CHARGING (المهم) ================= */

    @Transactional
    public Reservation stopCharging(Long reservationId, Double amount) {

        Reservation r = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));

        if (r.getStatus() != ReservationStatus.CHARGING) {
            throw new RuntimeException("NOT_CHARGING");
        }

        r.setEndTime(LocalDateTime.now());

        // 🔥 السعر القادم من الأوبيريتور
        r.setAmount(amount);

        r.setStatus(ReservationStatus.AWAITING_PAYMENT);

        return reservationRepository.save(r);
    }

    /* ================= USER: PAY ================= */

    @Transactional
    public void pay(Long reservationId, String method) {

        Reservation r = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));

        if (r.getStatus() != ReservationStatus.AWAITING_PAYMENT) {
            throw new RuntimeException("NOT_AWAITING_PAYMENT");
        }

        r.setPaymentMethod(method);
        r.setStatus(ReservationStatus.COMPLETED);
        r.setEndTime(LocalDateTime.now());
        r.setQueuePosition(null);

        reservationRepository.save(r);
    }

    /* ================= AUTO CLEAN ================= */

    @Scheduled(fixedRate = 300000)
    @Transactional
    public void autoCleanupReservations() {
        reservationRepository.cleanupExpiredReservations(
                ReservationStatus.COMPLETED,
                List.of(
                        ReservationStatus.QUEUED,
                        ReservationStatus.CHARGING
                ),
                LocalDateTime.now()
        );
    }
    /* ================= OPERATOR: FINAL COMPLETE ================= */

    // ✅ COMPLETE (SAFETY / MANUAL CLOSE)
    @Transactional
    public void completeReservation(Long reservationId) {

        Reservation r = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));

        r.setStatus(ReservationStatus.COMPLETED);
        r.setEndTime(LocalDateTime.now());
        r.setQueuePosition(null);

        reservationRepository.save(r);
    }


}
