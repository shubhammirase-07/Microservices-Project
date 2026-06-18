package com.example.auth.common.util;

import java.time.LocalDateTime;

public class DateUtil {

    private DateUtil() {
    }

    public static LocalDateTime now() {

        return LocalDateTime.now();
    }

    public static LocalDateTime otpExpiryTime() {

        return LocalDateTime.now()
                .plusMinutes(5);
    }
}