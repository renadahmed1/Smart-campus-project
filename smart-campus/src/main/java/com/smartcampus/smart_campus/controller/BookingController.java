package com.smartcampus.smart_campus.controller;

import com.smartcampus.smart_campus.dto.BookingRequest;
import com.smartcampus.smart_campus.model.Booking;
import com.smartcampus.smart_campus.model.User;
import com.smartcampus.smart_campus.repository.UserRepository;
import com.smartcampus.smart_campus.service.BookingService;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import com.smartcampus.smart_campus.dto.BookingResponse;

import java.util.List;

@RestController
@RequestMapping("/api")
public class BookingController {
    private final BookingService bookingService;
    private final UserRepository userRepository;
    public BookingController(BookingService bookingService,UserRepository userRepository) {
        this.bookingService = bookingService;
        this.userRepository = userRepository;
    }
    // student
    @PostMapping("/student/bookings")
    @ResponseStatus(HttpStatus.CREATED)
    public BookingResponse createBooking(@RequestBody BookingRequest request, Authentication authentication) {
        User student = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found."));
        Booking booking = bookingService.createBooking(request, student);
        return new BookingResponse(booking);
    }

    @GetMapping("/student/bookings")
    public List<BookingResponse> getStudentBookings(Authentication authentication) {
        User student = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found."));
        return bookingService.getStudentBookings(student)
                .stream()
                .map(BookingResponse::new)
                .toList();
    }

    @PatchMapping("/student/bookings/{id}/cancel")
    public BookingResponse cancelBooking(@PathVariable Long id, Authentication authentication) {
        User student = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found."));
        Booking booking = bookingService.cancelBooking(id, student);
        return new BookingResponse(booking);
    }
    // admin
    @GetMapping("/admin/bookings")
    public List<BookingResponse> getAllBookings() {
        return bookingService.getAllBookings().stream()
                .map(BookingResponse::new).toList();
    }
    @GetMapping("/admin/bookings/pending")
    public List<BookingResponse> getPendingBookings() {
        return bookingService.getPendingBookings().stream()
                .map(BookingResponse::new).toList();
    }
    @PatchMapping("/admin/bookings/{id}/approve")
    public BookingResponse approveBooking(@PathVariable Long id, Authentication authentication) {
        User admin = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found."));
        Booking booking = bookingService.approveBooking(id, admin);
        return new BookingResponse(booking);
    }
    @PatchMapping("/admin/bookings/{id}/reject")
    public BookingResponse rejectBooking(@PathVariable Long id, Authentication authentication) {
        User admin = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found."));
        Booking booking = bookingService.rejectBooking(id, admin);
        return new BookingResponse(booking);
    }
}