package com.example.auth.onboarding.register.service;

import com.example.auth.entity.User;
import com.example.auth.onboarding.register.dto.RegisterRequest;
import com.example.auth.onboarding.register.dto.RegisterResponse;
import com.example.auth.onboarding.register.exception.RegisterException;
import com.example.auth.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class RegisterServiceImpl implements RegisterService {

    private final UserRepository userRepository;

    @Override
    public RegisterResponse register(RegisterRequest request) {

        if (userRepository.findByMobileNo(request.getMobileNo()).isPresent()) {
            throw new RegisterException(
                    "User already exists with mobile number"
            );
        }

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RegisterException(
                    "User already exists with email"
            );
        }

        User user = User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .mobileNo(request.getMobileNo())
                .email(request.getEmail())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        User savedUser = userRepository.save(user);

        return RegisterResponse.builder()
                .id(savedUser.getId())
                .firstName(savedUser.getFirstName())
                .lastName(savedUser.getLastName())
                .mobileNo(savedUser.getMobileNo())
                .email(savedUser.getEmail())
                .message("User Registered Successfully")
                .build();
    }
}