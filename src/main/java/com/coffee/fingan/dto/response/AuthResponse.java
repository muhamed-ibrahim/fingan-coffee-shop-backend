package com.coffee.fingan.dto.response;

import com.coffee.fingan.entity.User;
import com.coffee.fingan.entity.enums.Role;
import org.springframework.boot.webmvc.autoconfigure.WebMvcProperties;

import java.util.UUID;

public record AuthResponse(
        UUID id,
        String name,
        String email,
        Role role
){
    public AuthResponse(User user){
        this(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRole()
        );
    }
}
