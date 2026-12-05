package com.coffee.fingan.dto.response;

import com.coffee.fingan.entity.User;
import com.coffee.fingan.entity.enums.Role;

import java.util.UUID;

public record UserResponse(
        UUID id,
        String name,
        String phone,
        String email,
        Role role,
        Boolean is_active
){
    public UserResponse(User user){
        this(
                user.getId(),
                user.getName(),
                user.getPhone(),
                user.getEmail(),
                user.getRole(),
                user.getIsActive()
        );
    }
}
