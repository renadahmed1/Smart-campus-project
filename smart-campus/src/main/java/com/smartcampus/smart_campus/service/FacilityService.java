package com.smartcampus.smart_campus.service;

import com.smartcampus.smart_campus.model.Facility;
import com.smartcampus.smart_campus.repository.FacilityRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FacilityService {
    private final FacilityRepository facilityRepository;
    public FacilityService(FacilityRepository facilityRepository) {
        this.facilityRepository = facilityRepository;
    }
    public List<Facility> getAllFacilities() {
        return facilityRepository.findAll();
    }
    public List<Facility> getActiveFacilities() {
        return facilityRepository.findByIsActiveTrue();
    }
    public Facility addFacility(Facility facility) {
        return facilityRepository.save(facility);
    }
    public Facility updateFacility(Long id, Facility updatedFacility) {
        Facility facility = facilityRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Facility not found"));
        facility.setName(updatedFacility.getName());
        facility.setType(updatedFacility.getType());
        facility.setLocation(updatedFacility.getLocation());
        facility.setCapacity(updatedFacility.getCapacity());
        return facilityRepository.save(facility);
    }
    public Facility deactivateFacility(Long id) {
        Facility facility = facilityRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Facility not found"));
        facility.setIsActive(false);
        return facilityRepository.save(facility);
    }
}
