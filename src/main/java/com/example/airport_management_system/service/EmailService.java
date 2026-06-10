package com.example.airport_management_system.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    @Value("${app.admin.email}")
    private String adminEmail;

    public void sendVerificationCode(String to, String code) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(adminEmail);
        message.setReplyTo(adminEmail);
        message.setTo(to);
        message.setSubject("Airport Management System - Verification Code");
        message.setText("""
                Welcome to Airport Management System.

                Your 6 digit verification code is: %s

                This code will expire in 10 minutes.

                Regards,
                Airport Admin Team
                """.formatted(code));

        mailSender.send(message);
    }

    public void sendLostItemReply(String to, String reply, Boolean available) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(adminEmail);
        message.setTo(to);
        message.setSubject("Airport Lost Item Inquiry Reply");
        message.setText("""
                Dear Customer,

                Lost item availability: %s

                Admin reply:
                %s

                Regards,
                Airport Admin Team
                """.formatted(available ? "Available" : "Not Available", reply));

        mailSender.send(message);
    }
}
