package com.ventry.Ventry.domain.repository;

import com.ventry.Ventry.domain.booking.Booking;

public interface BookingRepository {

    public Booking saveBooking(Booking booking);

    public Booking findBookingById(Long bookingId);
}
