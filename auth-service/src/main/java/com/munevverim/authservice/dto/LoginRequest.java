package com.munevverim.authservice.dto;

public record LoginRequest(
        String email,
        String password
) {
}