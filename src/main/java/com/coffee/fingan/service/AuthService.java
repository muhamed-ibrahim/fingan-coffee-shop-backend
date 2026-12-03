package com.coffee.fingan.service;

import com.coffee.fingan.dto.response.AuthResponse;
import com.coffee.fingan.dto.response.UserResponse;
import com.coffee.fingan.dto.response.LoginRequest;
import com.coffee.fingan.dto.response.RegisterRequest;
import com.coffee.fingan.entity.User;
import com.coffee.fingan.entity.enums.Role;
import com.coffee.fingan.repository.UserRepository;
import com.coffee.fingan.security.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class AuthService {
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final JwtService jwtService;

    public AuthService(PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager, UserRepository userRepository, JwtService jwtService) {
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.jwtService = jwtService;
    }
    public UserResponse register(RegisterRequest registerRequest){
        String email = registerRequest.email();
        if(userRepository.existsByEmail(email)){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Email already exists");
        }
        User user = User.builder()
                .name(registerRequest.name())
                .email(email)
                .password(passwordEncoder.encode(registerRequest.password()))
                .phone(registerRequest.phone())
                .role(Role.CUSTOMER)
                .build();

        userRepository.save(user);

        return new UserResponse(user);

    }

    public AuthResponse login(LoginRequest loginRequest){
        User user = userRepository.findByEmail(loginRequest.email()).
                orElseThrow(()-> new BadCredentialsException("Invalid email or password"));

        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequest.email(),loginRequest.password()));

        String token = jwtService.generateToken(user);

        return new AuthResponse(token,"Bearer",jwtService.extractExpiration(token),new UserResponse(user));
    }

    public UserResponse getUserData(){
        String email = SecurityContextHolder.getContext().getAuthentication().getName();

        User user  = userRepository.findByEmail(email).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"User not found"));

        return new UserResponse(user);
    }
}
