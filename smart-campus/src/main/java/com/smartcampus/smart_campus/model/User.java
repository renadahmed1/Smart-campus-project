package com.smartcampus.smart_campus.model;
import com.smartcampus.smart_campus.enums.Role;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name="users")
public class User {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false,length=150)
    private String fullName;
    @Column(unique=true,length=30)
    private String studentId;
    @Column(nullable=false,unique=true,length=150)
    private String email;
    @Column(nullable=false,length=255)
    private String password;
    @Enumerated(EnumType.STRING)
    @Column(nullable=false,length=20)
    private Role role;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    @PrePersist
    protected void onCreate() {
        createdAt=LocalDateTime.now();
        updatedAt=LocalDateTime.now();
    }
    @PreUpdate
    protected void onUpdate() {
        updatedAt=LocalDateTime.now();
    }
}
