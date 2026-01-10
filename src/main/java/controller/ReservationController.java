package com.ev.backend.controller;

import com.ev.backend.entity.Reservation;
import com.ev.backend.service.ReservationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import com.ev.backend.service.ChargerType;

@RestController
@RequestMapping("/api/reservations")
@CrossOrigin(origins = "*")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    /* ================= USER ================= */

    // 🔥 JOIN QUEUE → QUEUED
    @PostMapping("/join-queue")
    public Reservation joinQueue(
            @RequestParam Long userId,
            @RequestParam Long stationId,
            @RequestParam ChargerType chargerType
    )

    {
        return reservationService.joinQueue(userId, stationId, chargerType);
    }

    // 🔥 GET ACTIVE RESERVATION
    // (QUEUED / CHARGING / AWAITING_PAYMENT)
    @GetMapping("/active")
    public Reservation active(@RequestParam Long userId) {
        return reservationService.getActiveReservation(userId);
    }

    // ❌ CANCEL QUEUE (ONLY IF QUEUED)
    @PostMapping("/cancel-queue")
    public void cancelQueue(@RequestParam Long userId) {
        reservationService.cancelQueue(userId);
    }

    /* ================= OPERATOR ================= */

    // ▶️ START CHARGING (FIRST IN QUEUE)
    // QUEUED → CHARGING
    @PostMapping("/operator/start")
    public Reservation startCharging(
            @RequestParam Long stationId
    ) {
        return reservationService.startCharging(stationId);
    }

    // 📋 GET FULL LIST (QUEUED + CHARGING)
    @GetMapping("/operator/station/{stationId}/all")
    public List<Reservation> getAllForStation(
            @PathVariable Long stationId
    ) {
        return reservationService.getAllForStation(stationId);
    }

    // 🔥 GET CURRENT CHARGING ONLY
    @GetMapping("/operator/current")
    public Reservation getCurrentCharging(
            @RequestParam Long stationId
    ) {
        return reservationService.getCurrentCharging(stationId);
    }

    // ⛔ STOP CHARGING
    // CHARGING → AWAITING_PAYMENT
    @PostMapping("/operator/stop")
    public Reservation stopCharging(
            @RequestParam Long reservationId,
            @RequestParam Double amount
    ) {
        return reservationService.stopCharging(reservationId, amount);
    }


    /* ================= USER: PAYMENT ================= */

    // 💳 PAY
    // AWAITING_PAYMENT → COMPLETED
    @PostMapping("/pay")
    public void pay(
            @RequestParam Long reservationId,
            @RequestParam String method
    ) {
        reservationService.pay(reservationId, method);
    }

    /* ================= OPERATOR: FINAL COMPLETE ================= */

    // ✅ COMPLETE (SAFETY / MANUAL CLOSE)
    @PostMapping("/operator/complete")
    public void completeReservation(
            @RequestParam Long reservationId
    ) {
        reservationService.completeReservation(reservationId);
    }
}
