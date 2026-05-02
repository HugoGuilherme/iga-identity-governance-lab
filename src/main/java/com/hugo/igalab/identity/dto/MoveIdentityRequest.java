package com.hugo.igalab.identity.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record MoveIdentityRequest(

        @NotBlank(message = "Department is required")
        @Size(max = 80, message = "Department must have at most 80 characters")
        String department,

        @NotBlank(message = "Job title is required")
        @Size(max = 100, message = "Job title must have at most 100 characters")
        String jobTitle,

        @NotBlank(message = "Manager username is required")
        @Size(max = 80, message = "Manager username must have at most 80 characters")
        String managerUsername,

        @NotBlank(message = "Actor username is required")
        @Size(max = 80, message = "Actor username must have at most 80 characters")
        String actorUsername,

        @Size(max = 300, message = "Comment must have at most 300 characters")
        String comment
) {
}
