package com.ventry.Ventry.domain.repository;

import com.ventry.Ventry.application.dto.booking.BookingDTO;
import com.ventry.Ventry.domain.booking.Participant;
import org.springframework.stereotype.Repository;

import com.ventry.Ventry.domain.booking.Booking;

import java.util.List;

@Repository
public interface BookingRepository {
    Booking saveBooking(Booking booking);
    Booking findBookingById(Long bookingId);
    List<Booking> findBookingByEventId(Long eventId);
    List<Booking> findAllBookings();


    List<Participant> findParticipantByBookingId(Long bookingId);
}
