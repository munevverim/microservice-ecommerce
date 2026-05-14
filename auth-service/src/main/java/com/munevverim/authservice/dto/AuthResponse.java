package com.munevverim.authservice.dto;

public record AuthResponse(
        Long userId,
        String fullName,
        String email,
        String role,
        String token
) {
}