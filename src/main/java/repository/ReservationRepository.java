package com.ev.backend.repository;

import com.ev.backend.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    // 🔹 حجز نشط لمستخدم (للتحقق قبل الحجز)
    Optional<Reservation> findFirstByUserIdAndStatus(Long userId, String status);

    // 🔹 كل الحجوزات النشطة لمستخدم
    List<Reservation> findAllByUserIdAndStatus(Long userId, String status);

    // 🔹 كل الحجوزات حسب الحالة
    List<Reservation> findAllByStatus(String status);

    // 🔹 تاريخ الحجوزات للمستخدم (القديم – نتركه)
    List<Reservation> findAllByUserId(Long userId);

    // 🔹 الحجوزات المنتهية (تحسين)
    List<Reservation> findAllByStatusAndEndTimeBefore(
            String status,
            LocalDateTime time
    );

    // ✅ الجديد: History مع Station جاهزة (حل Lazy + 500)
    @Query("""
        SELECT r FROM Reservation r
        JOIN FETCH r.station
        WHERE r.user.id = :userId
        ORDER BY r.endTime DESC
    """)
    List<Reservation> findHistoryWithStation(@Param("userId") Long userId);
}
