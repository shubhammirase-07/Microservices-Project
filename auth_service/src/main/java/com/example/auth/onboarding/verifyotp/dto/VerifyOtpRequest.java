package com.example.auth.onboarding.verifyotp.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class VerifyOtpRequest {

    @NotBlank(message = "Mobile Number is required")
    @Pattern(
            regexp = "^[0-9]{10}$",
            message = "Mobile Number must be 10 digits"
    )
    private String mobileNo;

    @NotBlank(message = "OTP is required")
    private String otp;
}