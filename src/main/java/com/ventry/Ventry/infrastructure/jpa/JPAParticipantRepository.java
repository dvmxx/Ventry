package com.ventry.Ventry.infrastructure.jpa;

import com.ventry.Ventry.infrastructure.entity.BookingEntity;
import com.ventry.Ventry.infrastructure.entity.ParticipantEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JPAParticipantRepository extends JpaRepository<ParticipantEntity, Long> {

    public List<ParticipantEntity> findParticipantByBookingId(Long bookingId);

}
