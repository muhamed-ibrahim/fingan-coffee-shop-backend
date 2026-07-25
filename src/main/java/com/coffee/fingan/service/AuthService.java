package com.coffee.fingan.service;

import com.coffee.fingan.dto.response.AuthResponse;
import com.coffee.fingan.dto.response.LoginRequest;
import com.coffee.fingan.dto.response.RegisterRequest;
import com.coffee.fingan.entity.User;
import com.coffee.fingan.entity.enums.Role;
import com.coffee.fingan.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    public AuthService(PasswordEncoder passwordEncoder, UserRepository userRepository) {
        this.passwordEncoder = passwordEncoder;
        this.userRepository = userRepository;
    }
    public AuthResponse register(RegisterRequest registerRequest){
        if (userRepository.existsByEmail(registerRequest.email())){
            throw new RuntimeException("Email already exists");
        }

        User user = User.builder()
                .name(registerRequest.name())
                .email(registerRequest.email())
                .password(passwordEncoder.encode(registerRequest.password()))
                .role(Role.CUSTOMER)
                .build();
        userRepository.save(user);

        return  new AuthResponse(user);

    }

    public AuthResponse login(LoginRequest loginRequest){
        User user =  userRepository.findByEmail(loginRequest.email()).
                orElseThrow(()->new RuntimeException("Invalid email or password"));
        if(!passwordEncoder.matches(loginRequest.password(),user.getPassword()))
            throw new RuntimeException("Invalid email or password");
        return  new AuthResponse(user);

    }
}
