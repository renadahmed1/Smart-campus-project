package com.smartcampus.smart_campus.service;

import com.smartcampus.smart_campus.dto.ServiceRequestR;
import com.smartcampus.smart_campus.enums.ServiceRequestStatus;
import com.smartcampus.smart_campus.exception.InvalidServiceRequestStatusException;
import com.smartcampus.smart_campus.model.ServiceRequest;
import com.smartcampus.smart_campus.model.ServiceType;
import com.smartcampus.smart_campus.model.User;
import com.smartcampus.smart_campus.repository.ServiceRequestRepository;
import com.smartcampus.smart_campus.repository.ServiceTypeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceRequestService {
    private final ServiceRequestRepository serviceRequestRepository;
    private final ServiceTypeRepository serviceTypeRepository;

    public ServiceRequestService(ServiceRequestRepository serviceRequestRepository,ServiceTypeRepository serviceTypeRepository) {
        this.serviceRequestRepository = serviceRequestRepository;
        this.serviceTypeRepository = serviceTypeRepository;
    }

    public ServiceRequest createServiceRequest(ServiceRequestR request, User student) {
        ServiceType serviceType = serviceTypeRepository.findById(request.getServiceTypeId()).orElseThrow(() -> new RuntimeException("Service type not found."));
        if (!Boolean.TRUE.equals(serviceType.getIsActive())) {
            throw new RuntimeException("Service type is not available.");
        }
        ServiceRequest serviceRequest = new ServiceRequest();
        serviceRequest.setStudent(student);
        serviceRequest.setServiceType(serviceType);
        serviceRequest.setDescription(request.getDescription());
        serviceRequest.setStatus(ServiceRequestStatus.PENDING);
        return serviceRequestRepository.save(serviceRequest);
    }
    public List<ServiceRequest> getStudentRequests(User student) {
        return serviceRequestRepository.findByStudent(student);
    }
    public ServiceRequest cancelServiceRequest(Long requestId, User student) {
        ServiceRequest serviceRequest = serviceRequestRepository.findById(requestId).orElseThrow(() -> new RuntimeException("Service request not found."));
        if (!serviceRequest.getStudent().getId().equals(student.getId())) {
            throw new RuntimeException("You are not allowed to cancel this request.");
        }
        if (serviceRequest.getStatus() != ServiceRequestStatus.PENDING) {
            throw new InvalidServiceRequestStatusException("Only pending requests can be cancelled.");
        }
        serviceRequest.setStatus(ServiceRequestStatus.CANCELLED);
        return serviceRequestRepository.save(serviceRequest);
    }
    public List<ServiceRequest> getAllRequests() {
        return serviceRequestRepository.findAll();
    }
    public List<ServiceRequest> getPendingRequests() {
        return serviceRequestRepository.findByStatus(ServiceRequestStatus.PENDING);
    }
    public ServiceRequest approveRequest(Long requestId, User admin) {
        ServiceRequest serviceRequest = serviceRequestRepository.findById(requestId).orElseThrow(() -> new RuntimeException("Service request not found."));
        if (serviceRequest.getStatus() != ServiceRequestStatus.PENDING && serviceRequest.getStatus() != ServiceRequestStatus.IN_REVIEW) {
            throw new RuntimeException("This request cannot be approved.");
        }
        serviceRequest.setStatus(ServiceRequestStatus.APPROVED);
        serviceRequest.setReviewedBy(admin);
        return serviceRequestRepository.save(serviceRequest);
    }
    public ServiceRequest startReview(Long requestId, User admin) {
        ServiceRequest serviceRequest = serviceRequestRepository.findById(requestId).orElseThrow(() -> new RuntimeException("Service request not found."));
        if (serviceRequest.getStatus() != ServiceRequestStatus.PENDING) {
            throw new RuntimeException("Only pending requests can be reviewed.");
        }
        serviceRequest.setStatus(ServiceRequestStatus.IN_REVIEW);
        serviceRequest.setReviewedBy(admin);
        return serviceRequestRepository.save(serviceRequest);
    }
    public ServiceRequest rejectRequest(Long requestId, User admin) {
        ServiceRequest serviceRequest = serviceRequestRepository.findById(requestId).orElseThrow(() -> new RuntimeException("Service request not found."));
        if (serviceRequest.getStatus() != ServiceRequestStatus.PENDING && serviceRequest.getStatus() != ServiceRequestStatus.IN_REVIEW) {
            throw new RuntimeException("This request cannot be rejected.");
        }
        serviceRequest.setStatus(ServiceRequestStatus.REJECTED);
        serviceRequest.setReviewedBy(admin);
        return serviceRequestRepository.save(serviceRequest);
    }
}
