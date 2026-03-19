package com.inventory.controller;

import com.inventory.entity.User;
import com.inventory.repository.UserRepository;
import com.inventory.security.JwtUtil;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {

    private final UserRepository repo;
    private final JwtUtil jwt;

    public AuthController(UserRepository repo, JwtUtil jwt) {
        this.repo = repo;
        this.jwt = jwt;
    }

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return repo.save(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody User user) {
        User u = repo.findByUsername(user.getUsername()).orElseThrow();
        if (!u.getPassword().equals(user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }
        return jwt.generateToken(u.getUsername());
    }
}