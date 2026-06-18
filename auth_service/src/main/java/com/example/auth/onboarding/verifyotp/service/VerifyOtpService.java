package com.example.auth.onboarding.verifyotp.service;

import com.example.auth.onboarding.verifyotp.dto.VerifyOtpRequest;
import com.example.auth.onboarding.verifyotp.dto.VerifyOtpResponse;

public interface VerifyOtpService {

    VerifyOtpResponse verifyOtp(
            VerifyOtpRequest request);
}