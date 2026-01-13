package com.ventry.Ventry.domain.repository;

import com.ventry.Ventry.domain.booking.Participant;
import com.ventry.Ventry.domain.booking.ParticipantId;
import com.ventry.Ventry.domain.booking.BookingId;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ParticipantRepository {
    Participant save(Participant participant);

//    Participant saveWithBookingId(Participant participant, BookingId bookingId);

    Participant findById(ParticipantId id);

    List<Participant> findByBookingId(BookingId bookingId);

    List<Participant> findAll();

    void delete(ParticipantId id);
}
