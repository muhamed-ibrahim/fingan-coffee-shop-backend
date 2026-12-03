package com.coffee.fingan.dto.response;

import com.coffee.fingan.entity.User;

import java.util.UUID;

public record AuthResponse(String access_token,
                           String token_type,
                           Long expires_in,
                           UserResponse user)
{}
