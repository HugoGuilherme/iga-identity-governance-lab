package com.hugo.igalab.access.role.dto;

import java.time.Instant;

public record BusinessRoleResponse(
        Long id,
        String name,
        String description,
        boolean active,
        Instant createdAt,
        Instant updatedAt
) {
}
