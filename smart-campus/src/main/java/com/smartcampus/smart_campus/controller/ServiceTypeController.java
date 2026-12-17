package com.smartcampus.smart_campus.controller;

import com.smartcampus.smart_campus.model.ServiceType;
import com.smartcampus.smart_campus.service.ServiceTypeService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class ServiceTypeController {
    private final ServiceTypeService serviceTypeService;
    public ServiceTypeController(ServiceTypeService serviceTypeService) {
        this.serviceTypeService = serviceTypeService;
    }
    // student
    @GetMapping("/student/service-types")
    public List<ServiceType> getActiveServiceTypes() {
        return serviceTypeService.getActiveServiceTypes();
    }
    // admin
    @GetMapping("/admin/service-types")
    public List<ServiceType> getAllServiceTypes() {
        return serviceTypeService.getAllServiceTypes();
    }
    @PostMapping("/admin/service-types")
    @ResponseStatus(HttpStatus.CREATED)
    public ServiceType addServiceType(@RequestBody ServiceType serviceType) {
        return serviceTypeService.addServiceType(serviceType);
    }
    @PutMapping("/admin/service-types/{id}")
    public ServiceType updateServiceType(@PathVariable Long id, @RequestBody ServiceType serviceType){
        return serviceTypeService.updateServiceType(id, serviceType);
    }
    @PatchMapping("/admin/service-types/{id}/deactivate")
    public ServiceType deactivateServiceType(@PathVariable Long id) {
        return serviceTypeService.deactivateServiceType(id);
    }
}