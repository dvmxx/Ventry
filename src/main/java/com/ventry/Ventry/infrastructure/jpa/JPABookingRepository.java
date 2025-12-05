package com.ventry.Ventry.infrastructure.jpa;

import com.ventry.Ventry.infrastructure.entity.BookingEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JPABookingRepository extends JpaRepository<BookingEntity, Long> {
    int countByEventId(Long eventId);

    List<BookingEntity> findBookingByEventId(Long eventId);

    @Query("SELECT b FROM BookingEntity b WHERE b.eventId =:eventId AND b.checkedIn = false")
    List<BookingEntity> findNotCheckedInBookingByEventId(Long eventId);

    @Query("SELECT b FROM BookingEntity b WHERE b.eventId =:eventId AND b.checkedIn = true")
    List<BookingEntity> findCheckedInBookingByEventId(Long eventId);

    @Query("SELECT COALESCE(SUM(b.numberOfParticipants), 0) FROM BookingEntity b WHERE b.eventId = :eventId")
    int sumParticipantsByEventId(@Param("eventId") Long eventId);
}
