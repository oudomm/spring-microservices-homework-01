package dev.oudom.homework01.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateUserRequest(
        String name,
        @NotBlank(message = "Username is required")
        String username,
        @NotBlank(message = "Email is required")
        String email,
        String phoneNumber,
        @NotBlank(message = "Password is required")
        String password
) {
}
