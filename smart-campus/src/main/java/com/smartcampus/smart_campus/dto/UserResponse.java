package com.smartcampus.smart_campus.dto;

import com.smartcampus.smart_campus.enums.Role;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
public class UserResponse {
    private Long id;
    private String fullName;
    private String studentId;
    private String email;
    private Role role;
    private LocalDateTime createdAt;
}
