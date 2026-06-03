package com.re.btth3.dto;

import java.time.Instant;

public record ApiError(String message, Instant timestamp) {
    public static ApiError fromMessage(String message) {
        return new ApiError(message, Instant.now());
    }
}

