package com.example.auth.onboarding.login.service;

import com.example.auth.common.util.OtpGenerator;
import com.example.auth.entity.OtpVerification;
import com.example.auth.entity.User;
import com.example.auth.onboarding.login.dto.LoginRequest;
import com.example.auth.onboarding.login.dto.LoginResponse;
import com.example.auth.onboarding.login.exception.LoginException;
import com.example.auth.repository.OtpVerificationRepository;
import com.example.auth.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class LoginServiceImpl implements LoginService {

    private final UserRepository userRepository;

    private final OtpVerificationRepository otpVerificationRepository;

    @Override
    public LoginResponse login(LoginRequest request) {

        User user = userRepository
                .findByMobileNo(request.getMobileNo())
                .orElseThrow(() ->
                        new LoginException("User not found"));

        String otp = OtpGenerator.generateOtp();

        OtpVerification otpVerification =
                OtpVerification.builder()
                        .mobileNo(user.getMobileNo())
                        .otp(otp)
                        .verified(false)
                        .generatedAt(LocalDateTime.now())
                        .expiryTime(LocalDateTime.now().plusMinutes(5))
                        .build();

        otpVerificationRepository.save(otpVerification);

        return new LoginResponse(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getMobileNo(),
                user.getEmail(),
                otp
        );
    }
}