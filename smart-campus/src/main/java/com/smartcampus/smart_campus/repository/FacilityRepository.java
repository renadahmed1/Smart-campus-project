package com.smartcampus.smart_campus.repository;

import com.smartcampus.smart_campus.model.Facility;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FacilityRepository extends JpaRepository<Facility, Long> {
    List<Facility> findByIsActiveTrue();
}
