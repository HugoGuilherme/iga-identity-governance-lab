package com.hugo.igalab.access.assignment.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RevokeAccessAssignmentRequest(

        @NotBlank(message = "Revoked by is required")
        @Size(max = 80, message = "Revoked by must have at most 80 characters")
        String revokedBy
) {
}
