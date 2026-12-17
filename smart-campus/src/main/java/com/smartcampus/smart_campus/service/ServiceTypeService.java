package com.smartcampus.smart_campus.service;

import com.smartcampus.smart_campus.model.ServiceType;
import com.smartcampus.smart_campus.repository.ServiceTypeRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ServiceTypeService {
    private final ServiceTypeRepository serviceTypeRepository;
    public ServiceTypeService(ServiceTypeRepository serviceTypeRepository) {
        this.serviceTypeRepository = serviceTypeRepository;
    }
    // active
    public List<ServiceType> getActiveServiceTypes() {
        return serviceTypeRepository.findByIsActiveTrue();
    }
    // all
    public List<ServiceType> getAllServiceTypes() {
        return serviceTypeRepository.findAll();
    }

    public ServiceType addServiceType(ServiceType serviceType) {
        return serviceTypeRepository.save(serviceType);
    }

    public ServiceType updateServiceType(Long id, ServiceType updatedServiceType) {
        ServiceType serviceType = serviceTypeRepository.findById(id).orElseThrow(() -> new RuntimeException("Service type not found."));
        serviceType.setName(updatedServiceType.getName());
        serviceType.setDescription(updatedServiceType.getDescription());
        return serviceTypeRepository.save(serviceType);
    }

    public ServiceType deactivateServiceType(Long id) {
        ServiceType serviceType = serviceTypeRepository.findById(id).orElseThrow(() -> new RuntimeException("Service type not found."));
        serviceType.setIsActive(false);
        return serviceTypeRepository.save(serviceType);
    }

}