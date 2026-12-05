package com.coffee.fingan.dto.response;

import com.coffee.fingan.entity.enums.Role;
import jakarta.validation.constraints.*;

public record UserCreateRequest(
        @NotBlank(message = "name is required")
        String name,
        @NotBlank(message = "email is required")
        @Email(message = "invalid email format")
        String email,
        @NotBlank(message = "Phone number is required")
        @Pattern(
                regexp = "^[0-9]+$",
                message = "Phone number must contain digits only"
        )
        String phone,
        @Size(min = 8,message = "password must be at least 8")
        @NotBlank(message = "password is required")
        String password,
        @NotNull(message = "role is required")
        Role role
) {

    @AssertTrue(message = "role must be CASHIER or ADMIN")
    public boolean isRoleValid(){
        if(role == null)
            return true;
        return role == Role.ADMIN||role==Role.CASHIER;


    }
}
