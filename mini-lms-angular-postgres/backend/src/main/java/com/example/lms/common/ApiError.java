package com.example.lms.common;

import java.time.OffsetDateTime;
import java.util.Map;

public class ApiError {
    public final String message;
    public final OffsetDateTime timestamp = OffsetDateTime.now();
    public final Map<String, Object> details;

    public ApiError(String message, Map<String, Object> details) {
        this.message = message;
        this.details = details;
    }
}
