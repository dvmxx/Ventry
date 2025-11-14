package com.ventry.Ventry.infrastructure.jpa;

import com.ventry.Ventry.infrastructure.entity.BookingEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Component
public interface JPABookingRepository extends JpaRepository<BookingEntity, Long> {

    @Query("SELECT SUM(b.numberOfParticipants) FROM Booking b WHERE b.event.eventNumber = :eventNumber")
    int sumParticipantsByEventNumber(@Param("eventNumber") String eventNumber);

    // JPA "Derived Query"
    Optional<BookingEntity> findByBookingNumber(String bookingNumber);

}
