package com.hugo.igalab.identity.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ApproveJoinerRequest(

        @NotBlank(message = "Approver username is required")
        @Size(max = 80, message = "Approver username must have at most 80 characters")
        String approverUsername,

        @Size(max = 300, message = "Comment must have at most 300 characters")
        String comment
) {
}