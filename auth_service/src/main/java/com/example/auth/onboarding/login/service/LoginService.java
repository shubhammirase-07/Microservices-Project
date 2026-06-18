package com.example.auth.onboarding.login.service;

import com.example.auth.onboarding.login.dto.LoginRequest;
import com.example.auth.onboarding.login.dto.LoginResponse;

public interface LoginService {

    LoginResponse login(LoginRequest request);
}