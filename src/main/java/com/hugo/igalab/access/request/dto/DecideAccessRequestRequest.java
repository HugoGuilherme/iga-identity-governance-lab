package com.hugo.igalab.access.request.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record DecideAccessRequestRequest(

        @NotBlank(message = "Approver username is required")
        @Size(max = 80, message = "Approver username must have at most 80 characters")
        String approverUsername,

        @Size(max = 300, message = "Decision comment must have at most 300 characters")
        String decisionComment
) {
}
