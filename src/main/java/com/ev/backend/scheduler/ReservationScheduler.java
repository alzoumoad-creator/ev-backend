package com.ev.backend.scheduler;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ReservationScheduler {

    // 🔴 Scheduler معطّل مؤقتًا
    // لأن منطق الانتهاء صار:
    // start-charging / stop-charging من المحطة

    @Scheduled(fixedRate = 30_000)
    public void cleanExpiredReservations() {
        // intentionally empty
    }
}
