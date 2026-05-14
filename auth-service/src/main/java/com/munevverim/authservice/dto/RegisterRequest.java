package com.munevverim.authservice.dto;

public record RegisterRequest(
        String fullName,
        String email,
        String password
) {
}