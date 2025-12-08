package com.ventry.Ventry.infrastructure.jpa;

import com.ventry.Ventry.infrastructure.entity.ParticipantEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JPAParticipantRepository extends JpaRepository<ParticipantEntity, Long> {

}


