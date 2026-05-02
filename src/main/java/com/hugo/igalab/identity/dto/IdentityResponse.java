package com.hugo.igalab.identity.dto;

import java.time.Instant;

import com.hugo.igalab.identity.enums.IdentityStatus;

public record IdentityResponse(
        Long id,
        String fullName,
        String email,
        String username,
        String department,
        String jobTitle,
        String managerUsername,
        IdentityStatus status,
        Instant createdAt,
        Instant updatedAt
) {
}