package com.coffee.fingan.dto.response;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CategoryRequest(
        @NotBlank(message = "name is required.")
        @Size(max = 100,message = "name must not exceed 255 characters.")
        String name,
        @NotBlank(message = "description is required.")
        @Size(max = 255,message = "description must not exceed 255 characters.")
        String description,
        Boolean is_active
) {
}
