package com.hugo.igalab.audit.dto;

import com.hugo.igalab.audit.entity.AuditAction;

import java.time.Instant;

public record AuditEventResponse(
        Long id,
        AuditAction action,
        String actorUsername,
        String targetType,
        Long targetId,
        String targetUsername,
        String description,
        Instant createdAt
) {
}
