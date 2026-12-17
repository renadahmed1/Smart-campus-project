package com.smartcampus.smart_campus.controller;

import com.smartcampus.smart_campus.dto.AuthResponse;
import com.smartcampus.smart_campus.dto.LoginRequest;
import com.smartcampus.smart_campus.dto.RegisterRequest;
import com.smartcampus.smart_campus.dto.UserResponse;
import com.smartcampus.smart_campus.model.User;
import com.smartcampus.smart_campus.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class UserController {
    private final UserService userService;
    public UserController(UserService userService){
        this.userService=userService;
    }
    @PostMapping("/register")
    public UserResponse register(@Valid @RequestBody RegisterRequest registerRequest){
        User user = userService.register(registerRequest);
        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setFullName(user.getFullName());
        response.setStudentId(user.getStudentId());
        response.setEmail(user.getEmail());
        response.setRole(user.getRole());
        response.setCreatedAt(user.getCreatedAt());
        return response;
    }
    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest loginRequest){
        return userService.login(loginRequest);
    }
}
