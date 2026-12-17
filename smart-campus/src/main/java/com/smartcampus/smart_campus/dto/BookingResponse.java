package com.smartcampus.smart_campus.dto;

import com.smartcampus.smart_campus.enums.BookingStatus;
import com.smartcampus.smart_campus.enums.FacilityType;
import com.smartcampus.smart_campus.model.Booking;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Getter
@Setter
public class BookingResponse {
    private Long id;
    private Long studentId;
    private String studentName;
    private String studentEmail;
    private Long facilityId;
    private String facilityName;
    private FacilityType facilityType;
    private LocalDate bookingDate;
    private LocalTime startTime;
    private LocalTime endTime;
    private String purpose;
    private BookingStatus status;
    private String reviewedByName;
    private LocalDateTime createdAt;
    public BookingResponse(Booking booking) {
        this.id = booking.getId();
        this.studentId = booking.getStudent().getId();
        this.studentName = booking.getStudent().getFullName();
        this.studentEmail = booking.getStudent().getEmail();
        this.facilityId = booking.getFacility().getId();
        this.facilityName = booking.getFacility().getName();
        this.facilityType = booking.getFacility().getType();
        this.bookingDate = booking.getBookingDate();
        this.startTime = booking.getStartTime();
        this.endTime = booking.getEndTime();
        this.purpose = booking.getPurpose();
        this.status = booking.getStatus();
        if (booking.getReviewedBy() != null) {
            this.reviewedByName = booking.getReviewedBy().getFullName();
        }
        this.createdAt = booking.getCreatedAt();
    }
}
