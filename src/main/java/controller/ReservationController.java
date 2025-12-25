package com.ev.backend.controller;

import com.ev.backend.entity.Reservation;
import com.ev.backend.service.ReservationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@CrossOrigin(origins = "*")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    /* ==================== حجز ==================== */
    @PostMapping("/reserve")
    public Reservation reserve(
            @RequestParam Long userId,
            @RequestParam Long stationId
    ) {
        return reservationService.reserveStation(userId, stationId);
    }

    /* ==================== إلغاء الحجز ==================== */
    @PostMapping("/cancel-by-user")
    public void cancelByUser(@RequestParam Long userId) {
        reservationService.cancelReservationByUser(userId);
    }

    /* ==================== الحجز النشط ==================== */
    @GetMapping("/active")
    public Reservation getActiveReservation(@RequestParam Long userId) {
        return reservationService.getActiveReservation(userId);
    }

    /* ==================== History ==================== */
    @GetMapping("/history/{userId}")
    public List<Reservation> getUserHistory(@PathVariable Long userId) {
        return reservationService.getUserHistory(userId);
    }
}
