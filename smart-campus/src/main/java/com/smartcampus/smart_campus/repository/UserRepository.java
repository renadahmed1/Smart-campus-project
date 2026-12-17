package com.smartcampus.smart_campus.repository;
import com.smartcampus.smart_campus.enums.Role;
import com.smartcampus.smart_campus.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {
    Optional<User> findByEmail(String email);
    Optional<User> findByStudentId(String studentId);
    Optional<User> findByRole(Role role);
    boolean existsByEmail(String email);
    boolean existsByStudentId(String studentId);
}
