package com.ventry.Ventry.domain.repository;

import org.springframework.stereotype.Repository;

import com.ventry.Ventry.domain.booking.Booking;

import java.util.List;

@Repository
public interface BookingRepository {
    public Booking saveBooking(Booking booking);
    public Booking findBookingById(Long bookingId);
    List<Booking> findAllBookings();
}
