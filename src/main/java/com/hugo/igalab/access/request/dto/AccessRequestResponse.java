package com.hugo.igalab.access.request.dto;

import com.hugo.igalab.access.request.enums.AccessRequestStatus;

import java.time.Instant;

public record AccessRequestResponse(
        Long id,
        Long identityId,
        String identityUsername,
        Long businessRoleId,
        String businessRoleName,
        String requesterUsername,
        String justification,
        AccessRequestStatus status,
        String approverUsername,
        String decisionComment,
        Instant createdAt,
        Instant decidedAt
) {
}
