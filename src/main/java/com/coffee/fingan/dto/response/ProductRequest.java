package com.coffee.fingan.dto.response;

import com.coffee.fingan.entity.enums.ProductStatus;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record ProductRequest(
        @NotBlank(message = "name is required")
        @Size(max = 150, message = "name must not exceed 150 characters")
        String name,
        @NotBlank(message = "description is required")
        @Size(max = 500, message = "description must not exceed 500 characters")
        String description,
        @NotNull(message = "price is required")
        @Positive(message = "price must be greater than  zero")
        BigDecimal price,
        @Positive(message = "prep_time_minutes must be greater than  zero")
        @Max(value = 60,message = "prep_time_minutes must not exceed 60 min")
        Integer prep_time_minutes,
        ProductStatus status,
        @NotNull(message = "categoryId is required")
        Long categoryId,
        String image

) {
}
