package com.example.auth.onboarding.verifyotp.controller;

import com.example.auth.common.response.ApiResponse;
import com.example.auth.onboarding.verifyotp.dto.VerifyOtpRequest;
import com.example.auth.onboarding.verifyotp.dto.VerifyOtpResponse;
import com.example.auth.onboarding.verifyotp.service.VerifyOtpService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth/verify-otp")
@RequiredArgsConstructor
public class VerifyOtpController {

    private final VerifyOtpService verifyOtpService;

    @PostMapping
    public ResponseEntity<ApiResponse<VerifyOtpResponse>>
    verifyOtp(
            @Valid
            @RequestBody
            VerifyOtpRequest request) {

        VerifyOtpResponse response =
                verifyOtpService.verifyOtp(
                        request);

        ApiResponse<VerifyOtpResponse>
                apiResponse =
                new ApiResponse<>(
                        true,
                        "OTP Verified Successfully",
                        response
                );

        return ResponseEntity.ok(
                apiResponse);
    }
}