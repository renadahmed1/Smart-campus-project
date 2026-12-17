package com.smartcampus.smart_campus.repository;

import com.smartcampus.smart_campus.enums.BookingStatus;
import com.smartcampus.smart_campus.model.ServiceType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ServiceTypeRepository extends JpaRepository<ServiceType, Long> {
    List<ServiceType> findByIsActiveTrue();
}
