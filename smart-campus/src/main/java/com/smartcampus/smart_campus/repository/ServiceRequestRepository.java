package com.smartcampus.smart_campus.repository;

import com.smartcampus.smart_campus.enums.ServiceRequestStatus;
import com.smartcampus.smart_campus.model.ServiceRequest;
import com.smartcampus.smart_campus.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ServiceRequestRepository extends JpaRepository<ServiceRequest, Long> {
    List<ServiceRequest> findByStudent(User student);
    List<ServiceRequest> findByStatus(ServiceRequestStatus status);
}
