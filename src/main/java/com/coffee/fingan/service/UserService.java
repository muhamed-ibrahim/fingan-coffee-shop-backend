package com.coffee.fingan.service;

import com.coffee.fingan.dto.response.UpdateUserStatusRequest;
import com.coffee.fingan.dto.response.UserCreateRequest;
import com.coffee.fingan.dto.response.UserResponse;
import com.coffee.fingan.entity.User;
import com.coffee.fingan.entity.enums.Role;
import com.coffee.fingan.exception.AppException;
import com.coffee.fingan.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.security.Principal;
import java.util.UUID;

@Service
public class UserService implements UserDetailsService {

    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return this.userRepository.findByEmail(email).orElseThrow(()->new AppException(HttpStatus.NOT_FOUND,"user not found"));
    }

    public UserDetails loadUserById(UUID id) {

        return userRepository.findById(id)
                .orElseThrow(() ->
                        new AppException(HttpStatus.NOT_FOUND, "User not found"));
    }

    public Page<UserResponse>  listOfUsers(Role role, Boolean active, Pageable pageable) {
        Page<User> users;

        if(role != null && active == null) {
            users = userRepository.findByRole(role,pageable);
        }
        else if(role == null && active != null) {
            users = userRepository.findByIsActive(active,pageable);
        }
        else if(role != null && active != null) {
            users = userRepository.findByRoleAndIsActive(role,active,pageable);
        }else{
            users = userRepository.findAll(pageable);
        }
        System.out.println(users);


        return users.map(UserResponse::new);
    }


    public UserResponse addUser(UserCreateRequest request)
    {
        if(userRepository.existsByEmail(request.email())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Email already exists");
        }
        User user = User.builder()
                    .name(request.name())
                    .email(request.email())
                    .password(passwordEncoder.encode(request.password()))
                    .phone(request.phone())
                    .role(request.role()).build();

        return new UserResponse(userRepository.save(user));
    }

    public UserResponse changeUserStatus(UUID id, UpdateUserStatusRequest request, User authenticatedUser)
    {
        User user = userRepository.findById(id).
                orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"User not found"));

        user.setIsActive(request.status());

        // in case admin and want to active his account not allowed
        if (!request.status() && authenticatedUser.getId() == user.getId()) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN,"You cannot deactivate your own account");

        }

        return new UserResponse(userRepository.save(user));
    }

}
