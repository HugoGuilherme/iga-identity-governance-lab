package com.hugo.igalab.shared.exception;

import java.time.Instant;
import java.util.Map;

public record ApiErrorResponse(
        String title,
        String detail,
        int status,
        String instance,
        Instant timestamp,
        Map<String, String> fieldErrors
) {
    public static ApiErrorResponse of(
            String title,
            String detail,
            int status,
            String instance
    ) {
        return new ApiErrorResponse(
                title,
                detail,
                status,
                instance,
                Instant.now(),
                null
        );
    }

    public static ApiErrorResponse withFieldErrors(
            String title,
            String detail,
            int status,
            String instance,
            Map<String, String> fieldErrors
    ) {
        return new ApiErrorResponse(
                title,
                detail,
                status,
                instance,
                Instant.now(),
                fieldErrors
        );
    }
}