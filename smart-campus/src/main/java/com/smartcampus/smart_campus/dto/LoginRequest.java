package com.smartcampus.smart_campus.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginRequest {
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid Email format")
    @Size(max=150)
    private String email;
    @NotBlank(message = "Password is required")
    private String password;
}
