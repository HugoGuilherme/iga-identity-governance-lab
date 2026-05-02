package com.hugo.igalab.access.assignment.dto;

import com.hugo.igalab.access.assignment.enums.AccessAssignmentStatus;

import java.time.Instant;

public record AccessAssignmentResponse(
        Long id,
        Long identityId,
        String identityUsername,
        Long businessRoleId,
        String businessRoleName,
        AccessAssignmentStatus status,
        String assignedBy,
        Instant assignedAt,
        String revokedBy,
        Instant revokedAt
) {
}
