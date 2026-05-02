package com.hugo.igalab.access.request.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateAccessRequestRequest(

        @NotNull(message = "Identity id is required")
        Long identityId,

        @NotNull(message = "Business role id is required")
        Long businessRoleId,

        @NotBlank(message = "Requester username is required")
        @Size(max = 80, message = "Requester username must have at most 80 characters")
        String requesterUsername,

        @NotBlank(message = "Justification is required")
        @Size(max = 300, message = "Justification must have at most 300 characters")
        String justification
) {
}
