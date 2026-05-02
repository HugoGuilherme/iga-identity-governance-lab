package com.hugo.igalab.access.assignment.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateAccessAssignmentRequest(

        @NotNull(message = "Identity id is required")
        Long identityId,

        @NotNull(message = "Business role id is required")
        Long businessRoleId,

        @NotBlank(message = "Assigned by is required")
        @Size(max = 80, message = "Assigned by must have at most 80 characters")
        String assignedBy
) {
}
