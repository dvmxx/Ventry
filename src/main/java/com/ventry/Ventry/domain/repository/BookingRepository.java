package com.ventry.Ventry.domain.repository;

import com.ventry.Ventry.domain.booking.Booking;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookingRepository {
    public void save(Booking booking);
    public Booking findByNumber(String bookingNumber);
    public List<Booking> findAll();
    public int sumOfParticipantsByEventNumber(String eventNumber);
}
