package com.smartcampus.smart_campus.repository;

import com.smartcampus.smart_campus.enums.BookingStatus;
import com.smartcampus.smart_campus.model.Booking;
import com.smartcampus.smart_campus.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByStudent(User student);
    @Query("""
        SELECT COUNT(b) > 0
        FROM Booking b
        WHERE b.facility.id = :facilityId
        AND b.bookingDate = :bookingDate
        AND b.status = :status
        AND b.startTime < :requestedEnd
        AND b.endTime > :requestedStart
    """)
    boolean existsOverlappingBooking(
            @Param("facilityId") Long facilityId,
            @Param("bookingDate") LocalDate bookingDate,
            @Param("status") BookingStatus status,
            @Param("requestedEnd") LocalTime requestedEnd,
            @Param("requestedStart") LocalTime requestedStart
    );
    List<Booking> findByStatus(BookingStatus status);
}
