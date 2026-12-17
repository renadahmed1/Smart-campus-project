package com.smartcampus.smart_campus.controller;

import com.smartcampus.smart_campus.model.Facility;
import com.smartcampus.smart_campus.repository.FacilityRepository;
import com.smartcampus.smart_campus.service.FacilityService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class FacilityController {
    private final FacilityService  facilityService;
    public FacilityController(FacilityService facilityService) {
        this.facilityService = facilityService;
    }
    @GetMapping("/api/admin/facilities")
    public List<Facility> getAllFacilities() {
        return facilityService.getAllFacilities();
    }
    @GetMapping("/api/student/facilities")
    public List<Facility> getActiveFacilities() {
        return facilityService.getActiveFacilities();
    }
    @PostMapping("/api/admin/facilities")
    public Facility addFacility(@RequestBody Facility facility) {
        return facilityService.addFacility(facility);
    }
    // admin updates
    @PutMapping("/api/admin/facilities/{id}")
    public Facility updateFacility(@PathVariable Long id, @RequestBody Facility facility) {
        return facilityService.updateFacility(id, facility);
    }
    @PatchMapping("/api/admin/facilities/{id}/deactivate")
    public Facility deactivateFacility(@PathVariable Long id) {
        return facilityService.deactivateFacility(id);
    }
}
