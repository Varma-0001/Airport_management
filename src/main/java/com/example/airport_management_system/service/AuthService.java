package com.example.airport_management_system.service;

import com.example.airport_management_system.dto.*;
import com.example.airport_management_system.entity.AppUser;
import com.example.airport_management_system.entity.VerificationCode;
import com.example.airport_management_system.enums.UserRole;
import com.example.airport_management_system.repository.AppUserRepository;
import com.example.airport_management_system.repository.VerificationCodeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthService {

    private static final SecureRandom SECURE_RANDOM = new SecureRandom();

    private final AppUserRepository userRepository;
    private final VerificationCodeRepository verificationCodeRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final EmailService emailService;

    @Value("${app.admin.username}")
    private String adminUsername;

    @Value("${app.admin.password}")
    private String adminPassword;

    @Value("${app.admin.email}")
    private String adminEmail;

    @Transactional
    public String registerRequest(RegisterRequest request) {
        if (userRepository.existsByUsername(request.username())) {
            throw new IllegalArgumentException("Username already exists");
        }

        if (userRepository.existsByEmail(request.email())) {
            throw new IllegalArgumentException("Email already exists");
        }

        verificationCodeRepository.deleteByEmail(request.email());

        String code = String.format("%06d", SECURE_RANDOM.nextInt(1_000_000));

        VerificationCode verification = VerificationCode.builder()
                .username(request.username())
                .passwordHash(passwordEncoder.encode(request.password()))
                .email(request.email())
                .code(code)
                .expiresAt(LocalDateTime.now().plusMinutes(10))
                .build();

        verificationCodeRepository.save(verification);
        emailService.sendVerificationCode(request.email(), code);

        return "A 6 digit verification code was sent to " + request.email();
    }

    public String verifyCode(VerifyCodeRequest request) {
        VerificationCode verification = verificationCodeRepository
                .findTopByEmailOrderByCreatedAtDesc(request.email())
                .orElseThrow(() -> new IllegalArgumentException("Verification request not found"));

        if (verification.getExpiresAt().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Verification code expired");
        }

        if (!verification.getCode().equals(request.code())) {
            throw new IllegalArgumentException("Invalid verification code");
        }

        AppUser user = AppUser.builder()
                .username(verification.getUsername())
                .passwordHash(verification.getPasswordHash())
                .email(verification.getEmail())
                .role(UserRole.USER)
                .verified(true)
                .build();

        userRepository.save(user);
        verificationCodeRepository.delete(verification);

        return "Account registered successfully";
    }

    public LoginResponse userLogin(LoginRequest request) {
        AppUser user = userRepository.findByUsername(request.username())
                .orElseThrow(() -> new IllegalArgumentException("Invalid username or password"));

        if (!passwordEncoder.matches(request.password(), user.getPasswordHash())) {
            throw new IllegalArgumentException("Invalid username or password");
        }

        return new LoginResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                "USER",
                "User login successful"
        );
    }

    public LoginResponse adminLogin(LoginRequest request) {
        if (!adminUsername.equals(request.username()) || !adminPassword.equals(request.password())) {
            throw new IllegalArgumentException("Invalid admin username or password");
        }

        return new LoginResponse(
                0L,
                adminUsername,
                adminEmail,
                "ADMIN",
                "Admin login successful"
        );
    }
}
