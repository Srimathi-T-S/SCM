package com.SupplyChainManagement.SupplyChainManagement.auth.controller;

import com.SupplyChainManagement.SupplyChainManagement.apiResponse.ApiResponse;
import com.SupplyChainManagement.SupplyChainManagement.auth.dto.*;
import com.SupplyChainManagement.SupplyChainManagement.auth.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    /**
     * ADMIN creates users
     */
    @PreAuthorize("hasRole('ADMIN')")
   @PostMapping("/register")
    public ResponseEntity<ApiResponse> register(@Valid @RequestBody RegisterRequest req) {
        System.out.println("Inside service");
        authService.register(req);
        return new ResponseEntity<>(new ApiResponse<>
                ("User created successfully",req,200), HttpStatus.OK);
    }

    /**
     * LOGIN
     */
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid  @RequestBody LoginRequest req) {
        return ResponseEntity.ok(authService.login(req));
    }

    /**
     * REFRESH TOKEN
     */
    @PostMapping("/refresh")
    public ResponseEntity<AuthResponse> refresh(@Valid @RequestBody RefreshRequest req) {
        return ResponseEntity.ok(authService.refresh(req));
    }

    /**
     * LOGOUT current session
     */
    @PostMapping("/logout")
    public ResponseEntity<?> logout(@Valid @RequestBody LogoutRequest req) {
        authService.logout(req);
        return ResponseEntity.ok("Logged out");
    }

    /**
     * LOGOUT ALL sessions
     */
    @PostMapping("/logout-all")
    public ResponseEntity<?> logoutAll(Authentication authentication) {

        UUID userId = UUID.fromString(authentication.getName());
        authService.logoutAll(userId);

        return ResponseEntity.ok("Logged out from all devices");
    }
}
