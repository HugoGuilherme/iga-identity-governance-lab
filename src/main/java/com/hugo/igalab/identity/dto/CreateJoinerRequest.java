package com.hugo.igalab.identity.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateJoinerRequest(

        @NotBlank(message = "Full name is required")
        @Size(max = 120, message = "Full name must have at most 120 characters")
        String fullName,

        @NotBlank(message = "Email is required")
        @Email(message = "Email must be valid")
        @Size(max = 150, message = "Email must have at most 150 characters")
        String email,

        @NotBlank(message = "Username is required")
        @Size(max = 80, message = "Username must have at most 80 characters")
        String username,

        @NotBlank(message = "Department is required")
        @Size(max = 80, message = "Department must have at most 80 characters")
        String department,

        @NotBlank(message = "Job title is required")
        @Size(max = 100, message = "Job title must have at most 100 characters")
        String jobTitle,

        @NotBlank(message = "Manager username is required")
        @Size(max = 80, message = "Manager username must have at most 80 characters")
        String managerUsername
) {
}