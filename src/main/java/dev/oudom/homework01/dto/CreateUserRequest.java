package dev.oudom.homework01.dto;

import jakarta.validation.constraints.*;

public record CreateUserRequest(

        String name,

        @NotBlank(message = "Username is required")
        String username,

        @NotNull(message = "Age is required")
        @Min(value = 18, message = "Age must be at least 18")
        @Max(value = 120, message = "Age must be at most 120")
        @Positive(message = "Age must be positive")
        Integer age,

        @NotBlank(message = "Email is required")
        @Email(message = "Email must be valid")
        String email,

        String phoneNumber,

        @NotBlank(message = "Password is required")
        String password
) {
}
