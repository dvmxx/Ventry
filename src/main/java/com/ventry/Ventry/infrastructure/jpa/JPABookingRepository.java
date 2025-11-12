package com.ventry.Ventry.infrastructure.jpa;

import com.ventry.Ventry.infrastructure.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface JPABookingRepository extends JpaRepository<Booking, Long> {

    @Query("SELECT COALESCE(SUM(b.numberOfParticipants), 0) FROM Booking b WHERE b.event.id = :eventId")
    int sumParticipantsByEventId(@Param("eventId") Long eventId);
}
