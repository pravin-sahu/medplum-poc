package com.mb.common.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.mb.common.dto.ApiResponse;
import com.mb.common.dto.ForgotPasswordRequestDTO;
import com.mb.common.dto.LoginRequestDTO;
import com.mb.common.dto.LoginResponseDTO;
import com.mb.common.dto.ResetPasswordRequestDTO;
import com.mb.common.service.EmailService;
import com.mb.common.service.StaffService;

import java.util.List;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Validated
public class AuthController {

    private final StaffService staffService;
    private final EmailService emailService;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponseDTO>> login(@Valid @RequestBody LoginRequestDTO dto) {

        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>(true, "Login Successfull!", staffService.login(dto)));
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<String> forgotPassword(
            @Valid @RequestBody ForgotPasswordRequestDTO request) {
        staffService.forgotPassword(request);
        return ResponseEntity.ok("OTP sent to your registered email");
    }

    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword(
            @Valid @RequestBody ResetPasswordRequestDTO request) {
        staffService.resetPassword(request);
        return ResponseEntity.ok("Password reset successfully");
    }

    @PostMapping("/test-email")
    public String testEmail() {

        emailService.sendEmail("pravinsahu347@gmail.com", "Pravin", "This is test mail.  ", "Hello world");

        return "EmailSent";
    }

}