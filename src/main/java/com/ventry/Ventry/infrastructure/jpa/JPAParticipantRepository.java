package com.ventry.Ventry.infrastructure.jpa;

import com.ventry.Ventry.infrastructure.entity.BookingEntity;
import com.ventry.Ventry.infrastructure.entity.ParticipantEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JPAParticipantRepository extends JpaRepository<ParticipantEntity, Long> {

    public List<ParticipantEntity> findParticipantByBookingId(Long bookingId);

    @Query("SELECT COUNT(p) FROM ParticipantEntity p WHERE p.bookingId = :bookingId")
    int countParticipantsByBookingId(@Param("bookingId") Long bookingId);

    @Query("SELECT COUNT(p) FROM ParticipantEntity p WHERE p.bookingId = :bookingId AND p.present = true")
    int countPresentParticipantsByBookingId(@Param("bookingId") Long bookingId);

}
