package com.coffee.fingan.dto.response;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
    @NotBlank(message = "Name is required")
    String name,
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    String email,
    @NotBlank(message = "Password is required")
    @Size(min = 8,message = "Password must be at least 8 characters")
    String password,
    @NotBlank(message = "Phone number is required")
    @Pattern(
            regexp = "^[0-9]+$",
            message = "Phone number must contain digits only"
    )
    @Size(min = 11, max = 11, message = "Phone number must be exactly 11 digits")
    String phone
)
{}
