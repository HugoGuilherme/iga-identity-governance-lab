package com.hugo.igalab.access.role.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateBusinessRoleRequest(

        @NotBlank(message = "Role name is required")
        @Size(max = 80, message = "Role name must have at most 80 characters")
        String name,

        @NotBlank(message = "Description is required")
        @Size(max = 300, message = "Description must have at most 300 characters")
        String description,

        @NotBlank(message = "Actor username is required")
        @Size(max = 80, message = "Actor username must have at most 80 characters")
        String actorUsername
) {
}
