package com.example.airport_management_system.controller;

import com.example.airport_management_system.dto.LoginRequest;
import com.example.airport_management_system.dto.LoginResponse;
import com.example.airport_management_system.dto.RegisterRequest;
import com.example.airport_management_system.dto.VerifyCodeRequest;
import com.example.airport_management_system.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register-request")
    public String registerRequest(@Valid @RequestBody RegisterRequest request) {
        return authService.registerRequest(request);
    }

    @PostMapping("/verify")
    public String verifyCode(@Valid @RequestBody VerifyCodeRequest request) {
        return authService.verifyCode(request);
    }

    @PostMapping("/login")
    public LoginResponse userLogin(@Valid @RequestBody LoginRequest request) {
        return authService.userLogin(request);
    }

    @PostMapping("/admin-login")
    public LoginResponse adminLogin(@Valid @RequestBody LoginRequest request) {
        return authService.adminLogin(request);
    }
}