package com.coffee.fingan.dto.response;

import jakarta.validation.constraints.NotNull;

public record UpdateUserStatusRequest(
        @NotNull(message = "status is required")
        Boolean status
) {
}
