package com.smartcampus.smart_campus.service;

import com.smartcampus.smart_campus.dto.BookingRequest;
import com.smartcampus.smart_campus.enums.BookingStatus;
import com.smartcampus.smart_campus.exception.BookingConflictException;
import com.smartcampus.smart_campus.model.Booking;
import com.smartcampus.smart_campus.model.Facility;
import com.smartcampus.smart_campus.model.User;
import com.smartcampus.smart_campus.repository.BookingRepository;
import com.smartcampus.smart_campus.repository.FacilityRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class BookingService {
    private final BookingRepository bookingRepository;
    private final FacilityRepository facilityRepository;

    public BookingService(BookingRepository bookingRepository,FacilityRepository facilityRepository) {
        this.bookingRepository = bookingRepository;
        this.facilityRepository = facilityRepository;
    }

    public Booking createBooking(BookingRequest request, User student) {
        Facility facility = facilityRepository.findById(request.getFacilityId())
                .orElseThrow(() -> new RuntimeException("Facility not found."));
        if (!Boolean.TRUE.equals(facility.getIsActive())) {
            throw new RuntimeException("Facility is not available.");
        }
        if (request.getBookingDate().isBefore(LocalDate.now())) {
            throw new RuntimeException("Booking date cannot be in the past.");
        }
        if (!request.getEndTime().isAfter(request.getStartTime())) {
            throw new RuntimeException("End time must be after start time.");
        }
        Booking booking = new Booking();
        booking.setStudent(student);
        booking.setFacility(facility);
        booking.setBookingDate(request.getBookingDate());
        booking.setStartTime(request.getStartTime());
        booking.setEndTime(request.getEndTime());
        booking.setPurpose(request.getPurpose());
        booking.setStatus(BookingStatus.PENDING);
        return bookingRepository.save(booking);
    }
    public List<Booking> getStudentBookings(User student) {
        return bookingRepository.findByStudent(student);
    }

    public Booking cancelBooking(Long bookingId, User student) {
        Booking booking = bookingRepository.findById(bookingId).orElseThrow(() -> new RuntimeException("Booking not found."));
        if (!booking.getStudent().getId().equals(student.getId())) {
            throw new RuntimeException("You cannot cancel this booking.");
        }
        if (booking.getStatus()!=BookingStatus.PENDING && booking.getStatus()!=BookingStatus.APPROVED) {
            throw new RuntimeException("This booking cannot be cancelled.");
        }
        booking.setStatus(BookingStatus.CANCELLED);
        return bookingRepository.save(booking);
    }
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
    public List<Booking> getPendingBookings() {
        return bookingRepository.findByStatus(BookingStatus.PENDING);
    }

    @Transactional
    public Booking approveBooking(Long bookingId, User admin) {
        Booking booking = bookingRepository.findById(bookingId).orElseThrow(() -> new RuntimeException("Booking not found."));
        if (booking.getStatus() != BookingStatus.PENDING) {
            throw new RuntimeException("Only pending bookings can be approved.");
        }
        boolean hasConflict = bookingRepository.existsOverlappingBooking(
                booking.getFacility().getId(),
                booking.getBookingDate(),
                BookingStatus.APPROVED,
                booking.getEndTime(),
                booking.getStartTime()
        );
        if (hasConflict) {
            throw new BookingConflictException("This booking conflicts with another approved booking.");
        }
        booking.setStatus(BookingStatus.APPROVED);
        booking.setReviewedBy(admin);
        return bookingRepository.save(booking);
    }

    public Booking rejectBooking(Long bookingId, User admin) {
        Booking booking = bookingRepository.findById(bookingId).orElseThrow(() -> new RuntimeException("Booking not found."));
        if (booking.getStatus() != BookingStatus.PENDING) {
            throw new RuntimeException("Only pending bookings can be rejected.");
        }
        booking.setStatus(BookingStatus.REJECTED);
        booking.setReviewedBy(admin);
        return bookingRepository.save(booking);
    }
}