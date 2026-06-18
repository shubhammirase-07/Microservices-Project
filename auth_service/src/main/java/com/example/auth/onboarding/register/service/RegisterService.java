package com.example.auth.onboarding.register.service;

import com.example.auth.onboarding.register.dto.RegisterRequest;
import com.example.auth.onboarding.register.dto.RegisterResponse;

public interface RegisterService {

    RegisterResponse register(RegisterRequest request);
}