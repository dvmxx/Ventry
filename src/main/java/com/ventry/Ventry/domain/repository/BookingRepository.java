package com.ventry.Ventry.domain.repository;

import com.ventry.Ventry.application.dto.booking.BookingDTO;
import com.ventry.Ventry.domain.booking.BookingId;
import com.ventry.Ventry.domain.booking.Participant;
import com.ventry.Ventry.domain.event.EventId;
import org.springframework.stereotype.Repository;

import com.ventry.Ventry.domain.booking.Booking;

import java.util.List;

@Repository
public interface BookingRepository {
    Booking saveBooking(Booking booking);
    Booking findBookingById(BookingId bookingId);
    List<Booking> findBookingByEventId(EventId eventId);
    List<Booking> findAllBookings();


    List<Participant> findParticipantByBookingId(BookingId bookingId);
    void saveParticipants(List<Participant> participants);

    List<Booking> findCheckedInBookingByEventId(EventId eventId);
    List<Booking> findNotCheckedInBookingByEventId(EventId eventId);
    int countParticipantsByBookingId(BookingId bookingId);
    int countPresentParticipantsByBookingId(BookingId bookingId);
}
