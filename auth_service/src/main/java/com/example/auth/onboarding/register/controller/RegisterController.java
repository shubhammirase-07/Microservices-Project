package com.example.auth.onboarding.register.controller;

import com.example.auth.common.response.ApiResponse;
import com.example.auth.onboarding.register.dto.RegisterRequest;
import com.example.auth.onboarding.register.dto.RegisterResponse;
import com.example.auth.onboarding.register.service.RegisterService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth/register")
@RequiredArgsConstructor
public class RegisterController {

    private final RegisterService registerService;

    @PostMapping
    public ResponseEntity<ApiResponse<RegisterResponse>> register(
            @Valid @RequestBody RegisterRequest request) {

        RegisterResponse response =
                registerService.register(request);

        ApiResponse<RegisterResponse> apiResponse =
                new ApiResponse<>(
                        true,
                        "Registration Successful",
                        response
                );

        return ResponseEntity.ok(apiResponse);
    }
}