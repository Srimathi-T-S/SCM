package com.SupplyChainManagement.SupplyChainManagement.auth.service;


import com.SupplyChainManagement.SupplyChainManagement.auth.dto.*;
import com.SupplyChainManagement.SupplyChainManagement.auth.dto.RegisterRequest;
import com.SupplyChainManagement.SupplyChainManagement.exception.BadRequestException;
import com.SupplyChainManagement.SupplyChainManagement.security.JwtService;
import com.SupplyChainManagement.SupplyChainManagement.token.entity.RefreshToken;
import com.SupplyChainManagement.SupplyChainManagement.token.service.RefreshTokenService;
import com.SupplyChainManagement.SupplyChainManagement.user.Repository.UserRepo;
import com.SupplyChainManagement.SupplyChainManagement.user.entity.Role;
import com.SupplyChainManagement.SupplyChainManagement.user.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepo userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final RefreshTokenService refreshTokenService;

    // ADMIN ONLY
    public void register(RegisterRequest req) {

        if (req.getEmail() != null && userRepository.existsByEmail(req.getEmail())) {
            throw new BadRequestException("Email already exists");
        }

        if (req.getPhoneNo() != null && userRepository.existsByPhoneNo(req.getPhoneNo())) {
            throw new BadRequestException("Phone already exists");
        }

        User user = User.builder()
                .name(req.getName())
                .email(req.getEmail())
                .phoneNo(req.getPhoneNo())
                .passwordHash(passwordEncoder.encode(req.getPassword()))
                .role(req.getRole())
                .build();

        userRepository.save(user);
    }

    public AuthResponse login(LoginRequest req) {

        User user = userRepository.findByEmail(req.getEmailOrPhoneNo())
                .or(() -> userRepository.findByPhoneNo(req.getEmailOrPhoneNo()))
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(req.getPassword(), user.getPasswordHash())) {
            throw new RuntimeException("Invalid password");
        }

        String access = jwtService.generateAccessToken(user.getId(), user.getRole().name());
        String refresh = jwtService.generateRefreshToken(user.getId());

        Instant expiry = jwtService.refreshTokenExpiryInstant();
        refreshTokenService.create(user, refresh, expiry);

        return new AuthResponse(access, refresh);
    }

    public AuthResponse refresh(RefreshRequest req) {

        RefreshToken token = refreshTokenService.verify(req.getRefreshToken());

        User user = token.getUser();

        token.setRevoked(true);

        String newRefresh = jwtService.generateRefreshToken(user.getId());
        refreshTokenService.create(user, newRefresh, jwtService.refreshTokenExpiryInstant());

        String newAccess = jwtService.generateAccessToken(user.getId(), user.getRole().name());

        return new AuthResponse(newAccess, newRefresh);
    }

    public void logout(LogoutRequest req) {
        refreshTokenService.revoke(req.getRefreshToken());
    }

    public void logoutAll(UUID userId) {
        refreshTokenService.revokeAllForUser(userId);
    }
}
