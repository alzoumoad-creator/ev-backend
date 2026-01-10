package com.ev.backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ================= BASIC INFO =================
    @Column(nullable = false)
    private String name;

    // Optional (مش أساسي)
    @Column(unique = true)
    private String email;

    // 🔐 Password MUST be encrypted
    @Column(nullable = false)
    private String password;

    // USER / ADMIN
    @Column(nullable = false)
    private String role = "USER";

    // 📱 Phone is the MAIN identifier
    @Column(unique = true)
    private String phone;

    // ================= VERIFICATION =================
    @Column(name = "phone_verified")
    private boolean phoneVerified = false;

    @Column(name = "otp_code")
    private String otpCode;

    @Column(name = "otp_expiry")
    private LocalDateTime otpExpiry;

    // ================= STATUS =================
    // PENDING / ACTIVE / BLOCKED
    @Column(nullable = false)
    private String status = "PENDING";

    // ================= AUDIT =================
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
