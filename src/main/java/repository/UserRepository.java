package com.ev.backend.repository;

import com.ev.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);   // ✅ هذا السطر ناقصك

    Optional<User> findByPhone(String phone);

    boolean existsByPhone(String phone);   // (مفيد لإضافة الهاتف)
}
