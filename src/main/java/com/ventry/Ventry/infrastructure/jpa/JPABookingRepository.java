package com.ventry.Ventry.infrastructure.jpa;

import com.ventry.Ventry.infrastructure.entity.BookingEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface JPABookingRepository extends JpaRepository<BookingEntity, Long> {

    @Query("SELECT SUM(b.numberOfParticipants) FROM Booking b WHERE b.event.eventNumber = :eventNumber")
    int sumParticipantsByEventNumber(@Param("eventNumber") String eventNumber);

    // JPA "Derived Query"
    BookingEntity findByBookingNumber(String bookingNumber);

}
