package com.smartcampus.smart_campus.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequest {
    @NotBlank(message = "Full name is required")
    @Size(max=150)
    private String fullName;
    @NotBlank(message = "Student ID is required")
    @Size(max=30)
    private String studentId;
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    @Size(max=150)
    private String email;
    @NotBlank(message = "Password is required")
    @Size(min=8,max=100)
    private String password;
    @NotBlank(message = "Confirm password is required")
    private String confirmPassword;
}
