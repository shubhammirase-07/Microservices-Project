package com.example.auth.onboarding.verifyotp.service;

import com.example.auth.entity.OtpVerification;
import com.example.auth.entity.User;
import com.example.auth.onboarding.verifyotp.dto.VerifyOtpRequest;
import com.example.auth.onboarding.verifyotp.dto.VerifyOtpResponse;
import com.example.auth.onboarding.verifyotp.exception.VerifyOtpException;
import com.example.auth.repository.OtpVerificationRepository;
import com.example.auth.repository.UserRepository;
import com.example.auth.security.jwt.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class VerifyOtpServiceImpl
        implements VerifyOtpService {

    private final OtpVerificationRepository otpVerificationRepository;

    private final UserRepository userRepository;

    private final JwtService jwtService;

    @Override
    public VerifyOtpResponse verifyOtp(
            VerifyOtpRequest request) {

        OtpVerification otpVerification =
                otpVerificationRepository
                        .findTopByMobileNoOrderByGeneratedAtDesc(
                                request.getMobileNo())
                        .orElseThrow(() ->
                                new VerifyOtpException(
                                        "OTP not found"));

        if (!otpVerification.getOtp()
                .equals(request.getOtp())) {

            throw new VerifyOtpException(
                    "Invalid OTP");
        }

        if (LocalDateTime.now()
                .isAfter(otpVerification.getExpiryTime())) {

            throw new VerifyOtpException(
                    "OTP Expired");
        }

        otpVerification.setVerified(true);

        otpVerificationRepository.save(
                otpVerification);

        User user = userRepository
                .findByMobileNo(
                        request.getMobileNo())
                .orElseThrow(() ->
                        new VerifyOtpException(
                                "User not found"));

        String token =
                jwtService.generateToken(
                        user.getMobileNo());

        return new VerifyOtpResponse(
                true,
                token
        );
    }
}