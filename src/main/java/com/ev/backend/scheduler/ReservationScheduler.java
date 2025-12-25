package com.ev.backend.scheduler;

import com.ev.backend.service.ReservationService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ReservationScheduler {

    private final ReservationService reservationService;

    public ReservationScheduler(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    // 🔴 كل 30 ثانية ينظف الحجوزات المنتهية
    @Scheduled(fixedRate = 30_000)
    public void cleanExpiredReservations() {
        reservationService.expireOldReservations();
    }
}
