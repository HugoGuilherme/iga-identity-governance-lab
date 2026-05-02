package com.hugo.igalab.identity.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record LeaverRequest(

        @NotBlank(message = "Actor username is required")
        @Size(max = 80, message = "Actor username must have at most 80 characters")
        String actorUsername,

        @Size(max = 300, message = "Comment must have at most 300 characters")
        String comment
) {
}
