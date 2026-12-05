package com.coffee.fingan.controller;

import com.coffee.fingan.dto.response.UpdateUserStatusRequest;
import com.coffee.fingan.dto.response.UserCreateRequest;
import com.coffee.fingan.entity.User;
import com.coffee.fingan.entity.enums.Role;
import com.coffee.fingan.service.UserService;
import com.coffee.fingan.shared.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;


@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }
    @GetMapping
    public ResponseEntity<Object> listUsers(@RequestParam(value = "role",required = false) Role role,
                                            @RequestParam(value = "active",required = false) Boolean active
                                            , @PageableDefault(size = 10,direction = Sort.Direction.ASC) Pageable pageable) {

        return ApiResponse.success("users retrivied successfully.",userService.listOfUsers(role,active,pageable), HttpStatus.OK);

    }

    @PostMapping
    public ResponseEntity<Object> createUser(@Valid @RequestBody UserCreateRequest  userCreateRequest) {
        return ApiResponse.success("user created successfully.",userService.addUser(userCreateRequest),HttpStatus.CREATED);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Object> updateUserStatus(@PathVariable("id") UUID id, @Valid @RequestBody UpdateUserStatusRequest request, @AuthenticationPrincipal User principal){
        return ApiResponse.success("user status updated successfully.",userService.changeUserStatus(id, request,principal),HttpStatus.OK);
    }

}
