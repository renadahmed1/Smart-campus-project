package com.smartcampus.smart_campus.dto;
import com.smartcampus.smart_campus.enums.ServiceRequestStatus;
import com.smartcampus.smart_campus.model.ServiceRequest;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
public class ServiceRequestResponse {
    private Long id;
    private Long studentId;
    private String studentName;
    private String studentEmail;
    private Long serviceTypeId;
    private String serviceTypeName;
    private String description;
    private ServiceRequestStatus status;
    private String reviewedByName;
    private LocalDateTime createdAt;
    public ServiceRequestResponse(ServiceRequest request) {
        this.id = request.getId();
        this.studentId = request.getStudent().getId();
        this.studentName = request.getStudent().getFullName();
        this.studentEmail = request.getStudent().getEmail();
        this.serviceTypeId = request.getServiceType().getId();
        this.serviceTypeName = request.getServiceType().getName();
        this.description = request.getDescription();
        this.status = request.getStatus();
        if (request.getReviewedBy() != null) {
            this.reviewedByName = request.getReviewedBy().getFullName();
        }
        this.createdAt = request.getCreatedAt();
    }
}
