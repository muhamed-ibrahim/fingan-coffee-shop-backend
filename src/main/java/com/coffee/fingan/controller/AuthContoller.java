package com.coffee.fingan.controller;

import com.coffee.fingan.dto.response.LoginRequest;
import com.coffee.fingan.dto.response.RegisterRequest;
import com.coffee.fingan.service.AuthService;
import com.coffee.fingan.shared.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthContoller {
    private final AuthService authService;

    public AuthContoller(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<Object> register(@Valid @RequestBody RegisterRequest registerRequest){
        return ApiResponse.success("user register successfully.",authService.register(registerRequest), HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<Object> login(@Valid @RequestBody LoginRequest loginRequest){
        return ApiResponse.success("user login successfully.",authService.login(loginRequest), HttpStatus.OK);
    }
}
