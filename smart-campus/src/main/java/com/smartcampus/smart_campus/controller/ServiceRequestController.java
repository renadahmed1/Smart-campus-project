package com.smartcampus.smart_campus.controller;

import com.smartcampus.smart_campus.dto.ServiceRequestR;
import com.smartcampus.smart_campus.dto.ServiceRequestResponse;
import com.smartcampus.smart_campus.model.ServiceRequest;
import com.smartcampus.smart_campus.model.User;
import com.smartcampus.smart_campus.repository.UserRepository;
import com.smartcampus.smart_campus.service.ServiceRequestService;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ServiceRequestController {
    private final ServiceRequestService serviceRequestService;
    private final UserRepository userRepository;
    public ServiceRequestController(ServiceRequestService serviceRequestService,UserRepository userRepository) {
        this.serviceRequestService = serviceRequestService;
        this.userRepository = userRepository;
    }
    // student
    @PostMapping("/student/service-requests")
    @ResponseStatus(HttpStatus.CREATED)
    public ServiceRequestResponse createServiceRequest(@RequestBody ServiceRequestR request, Authentication authentication) {
        User student = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found."));
        ServiceRequest serviceRequest = serviceRequestService.createServiceRequest(request, student);
        return new ServiceRequestResponse(serviceRequest);
    }
    @GetMapping("/student/service-requests")
    public List<ServiceRequestResponse> getStudentRequests(Authentication authentication) {
        User student = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found."));
        return serviceRequestService.getStudentRequests(student).stream()
                .map(ServiceRequestResponse::new).toList();
    }
    @PatchMapping("/student/service-requests/{id}/cancel")
    public ServiceRequestResponse cancelServiceRequest(@PathVariable Long id,Authentication authentication) {
        User student = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found."));
        ServiceRequest request = serviceRequestService.cancelServiceRequest(id, student);
        return new ServiceRequestResponse(request);
    }
    // admin
    @GetMapping("/admin/service-requests")
    public List<ServiceRequestResponse> getAllRequests() {
        return serviceRequestService.getAllRequests().stream()
                .map(ServiceRequestResponse::new).toList();
    }
    @GetMapping("/admin/service-requests/pending")
    public List<ServiceRequestResponse> getPendingRequests() {
        return serviceRequestService.getPendingRequests().stream()
                .map(ServiceRequestResponse::new).toList();
    }
    @PatchMapping("/admin/service-requests/{id}/review")
    public ServiceRequestResponse startReview(@PathVariable Long id,Authentication authentication) {
        User admin = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found."));
        ServiceRequest request = serviceRequestService.startReview(id, admin);
        return new ServiceRequestResponse(request);
    }
    @PatchMapping("/admin/service-requests/{id}/approve")
    public ServiceRequestResponse approveRequest(@PathVariable Long id,Authentication authentication) {
        User admin = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found."));
        ServiceRequest request = serviceRequestService.approveRequest(id, admin);
        return new ServiceRequestResponse(request);
    }
    @PatchMapping("/admin/service-requests/{id}/reject")
    public ServiceRequestResponse rejectRequest(@PathVariable Long id, Authentication authentication) {
        User admin = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found."));
        ServiceRequest request = serviceRequestService.rejectRequest(id, admin);
        return new ServiceRequestResponse(request);
    }
}
