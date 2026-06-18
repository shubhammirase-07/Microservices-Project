package com.example.auth.onboarding.login.controller;

import com.example.auth.common.response.ApiResponse;
import com.example.auth.onboarding.login.dto.LoginRequest;
import com.example.auth.onboarding.login.dto.LoginResponse;
import com.example.auth.onboarding.login.service.LoginService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth/login")
@RequiredArgsConstructor
public class LoginController {

    private final LoginService loginService;

    @PostMapping
    public ResponseEntity<ApiResponse<LoginResponse>> login(
            @Valid @RequestBody LoginRequest request) {

        LoginResponse response =
                loginService.login(request);

        ApiResponse<LoginResponse> apiResponse =
                new ApiResponse<>(
                        true,
                        "OTP Generated Successfully",
                        response
                );

        return ResponseEntity.ok(apiResponse);
    }
}