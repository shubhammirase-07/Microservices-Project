package com.example.auth.onboarding.register.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegisterResponse {

    private Long id;

    private String firstName;

    private String lastName;

    private String mobileNo;

    private String email;

    private String message;
}