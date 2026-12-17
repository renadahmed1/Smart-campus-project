package com.smartcampus.smart_campus.service;

import com.smartcampus.smart_campus.dto.AuthResponse;
import com.smartcampus.smart_campus.dto.LoginRequest;
import com.smartcampus.smart_campus.dto.RegisterRequest;
import com.smartcampus.smart_campus.dto.UserResponse;
import com.smartcampus.smart_campus.enums.Role;
import com.smartcampus.smart_campus.exception.EmailAlreadyExistsException;
import com.smartcampus.smart_campus.exception.InvalidCredentialsException;
import com.smartcampus.smart_campus.exception.PasswordMismatchException;
import com.smartcampus.smart_campus.exception.StudentIdAlreadyExistsException;
import com.smartcampus.smart_campus.model.User;
import com.smartcampus.smart_campus.repository.UserRepository;
import com.smartcampus.smart_campus.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    public UserService(UserRepository userRepository,PasswordEncoder passwordEncoder,JwtService jwtService) {
        this.userRepository=userRepository;
        this.passwordEncoder=passwordEncoder;
        this.jwtService=jwtService;
    }
    public User register(RegisterRequest request){
        if (!request.getPassword().equals(request.getConfirmPassword())){
            throw new PasswordMismatchException("Passwords don't match.");
        }
        if(userRepository.existsByEmail(request.getEmail())){
            throw new EmailAlreadyExistsException("Email already exist.");
        }
        if(userRepository.existsByStudentId(request.getStudentId())) {
            throw new StudentIdAlreadyExistsException("Student Id already exist.");
        }
        User user = new User();
        user.setFullName(request.getFullName());
        user.setStudentId(request.getStudentId());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.STUDENT);
        return userRepository.save(user);
    }
    public AuthResponse login(LoginRequest request){
        User user = userRepository.findByEmail(request.getEmail()).orElseThrow(() -> new InvalidCredentialsException("Invalid email or password."));
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new InvalidCredentialsException("Invalid email or password.");
        }
        String token = jwtService.generateToken(user);
        AuthResponse authResponse = new AuthResponse();
        authResponse.setToken(token);
        UserResponse userResponse = new UserResponse();
        userResponse.setId(user.getId());
        userResponse.setFullName(user.getFullName());
        userResponse.setEmail(user.getEmail());
        userResponse.setRole(user.getRole());
        userResponse.setStudentId(user.getStudentId());
        userResponse.setCreatedAt(user.getCreatedAt());
        authResponse.setUser(userResponse);
        return authResponse;
    }


}
