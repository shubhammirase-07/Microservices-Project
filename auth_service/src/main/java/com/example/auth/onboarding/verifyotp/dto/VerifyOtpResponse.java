package com.example.auth.onboarding.verifyotp.dto;

public class VerifyOtpResponse {

    private Boolean otpVerified;

    private String token;

    public VerifyOtpResponse() {
    }

    public VerifyOtpResponse(Boolean otpVerified,
                             String token) {
        this.otpVerified = otpVerified;
        this.token = token;
    }

    public Boolean getOtpVerified() {
        return otpVerified;
    }

    public void setOtpVerified(Boolean otpVerified) {
        this.otpVerified = otpVerified;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}