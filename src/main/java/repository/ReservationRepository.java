package com.ev.backend.repository;

import com.ev.backend.entity.Reservation;
import com.ev.backend.entity.ReservationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    // ===============================
    // 🔥 الحجز النشط الوحيد للمستخدم
    // (QUEUED / CHARGING / AWAITING_PAYMENT)
    // ===============================
    @Query("""
        SELECT r FROM Reservation r
        WHERE r.user.id = :userId
        AND r.status IN (:activeStatuses)
        ORDER BY r.createdAt DESC
    """)
    Optional<Reservation> findActiveReservation(
            @Param("userId") Long userId,
            @Param("activeStatuses") List<ReservationStatus> activeStatuses
    );

    // ===============================
    // 🔥 OPERATOR: Queue + Charging (FIFO حقيقي)
    // ===============================
    @Query("""
        SELECT r FROM Reservation r
        WHERE r.station.id = :stationId
        AND r.status IN (:statuses)
        ORDER BY 
          CASE WHEN r.status = 'CHARGING' THEN 0 ELSE 1 END,
          r.createdAt ASC
    """)
    List<Reservation> findOperatorQueue(
            @Param("stationId") Long stationId,
            @Param("statuses") List<ReservationStatus> statuses
    );

    // ===============================
    // 🔥 تنظيف الحجوزات المنتهية
    // ===============================
    @Modifying
    @Query("""
        UPDATE Reservation r
        SET r.status = :newStatus
        WHERE r.status IN (:activeStatuses)
        AND r.endTime IS NOT NULL
        AND r.endTime < :now
    """)
    int cleanupExpiredReservations(
            @Param("newStatus") ReservationStatus newStatus,
            @Param("activeStatuses") List<ReservationStatus> activeStatuses,
            @Param("now") LocalDateTime now
    );
}
