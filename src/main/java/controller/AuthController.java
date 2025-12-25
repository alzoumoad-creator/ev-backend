package com.ev.backend.controller;

import com.ev.backend.entity.User;
import com.ev.backend.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final UserRepository userRepo;

    public AuthController(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    // ================= REGISTER =================
    @PostMapping("/register")
    public User register(@RequestBody User user) {

        // تأكد ما في إيميل مكرر
        if (userRepo.findByEmail(user.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        user.setRole("USER");
        return userRepo.save(user);
    }

    // ================= LOGIN =================
    @PostMapping("/login")
    public User login(@RequestBody User user) {

        return userRepo.findByEmail(user.getEmail())
                .filter(u -> u.getPassword().equals(user.getPassword()))
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));
    }
}
