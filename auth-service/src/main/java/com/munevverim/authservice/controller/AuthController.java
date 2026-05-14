package com.munevverim.authservice.controller;

import com.munevverim.authservice.dto.AuthResponse;
import com.munevverim.authservice.dto.LoginRequest;
import com.munevverim.authservice.dto.RegisterRequest;
import com.munevverim.authservice.service.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public AuthResponse register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }
}