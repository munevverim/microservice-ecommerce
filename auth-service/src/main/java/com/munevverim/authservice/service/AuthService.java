package com.munevverim.authservice.service;

import com.munevverim.authservice.dto.AuthResponse;
import com.munevverim.authservice.dto.LoginRequest;
import com.munevverim.authservice.dto.RegisterRequest;
import com.munevverim.authservice.entity.AppUser;
import com.munevverim.authservice.repository.UserRepository;
import com.munevverim.authservice.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService
    ) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new RuntimeException("Email already exists");
        }

        AppUser user = new AppUser(
                request.fullName(),
                request.email(),
                passwordEncoder.encode(request.password()),
                "USER"
        );

        AppUser savedUser = userRepository.save(user);
        String token = jwtService.generateToken(savedUser);

        return mapToAuthResponse(savedUser, token);
    }

    public AuthResponse login(LoginRequest request) {
        AppUser user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(request.password(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        String token = jwtService.generateToken(user);

        return mapToAuthResponse(user, token);
    }

    private AuthResponse mapToAuthResponse(AppUser user, String token) {
        return new AuthResponse(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getRole(),
                token
        );
    }
}