package com.ventry.Ventry.infrastructure.repositoryImplementation;

import com.ventry.Ventry.domain.booking.Participant;
import com.ventry.Ventry.domain.booking.ParticipantId;
import com.ventry.Ventry.domain.booking.BookingId;
import com.ventry.Ventry.domain.repository.ParticipantRepository;
import com.ventry.Ventry.infrastructure.entity.ParticipantEntity;
import com.ventry.Ventry.infrastructure.jpa.JPAParticipantRepository;
import com.ventry.Ventry.infrastructure.mapper.ParticipantEntityMapper;
import com.ventry.Ventry.infrastructure.jpa.JPABookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ParticipantRepositoryImplementation implements ParticipantRepository {

    @Autowired
    JPAParticipantRepository jpaParticipantRepository;

    @Autowired
    JPABookingRepository jpaBookingRepository;

    @Autowired
    ParticipantEntityMapper participantEntityMapper;

    @Override
    public Participant save(Participant participant) {
        ParticipantEntity entity = jpaParticipantRepository.save(
                participantEntityMapper.toEntity(participant));
        return participantEntityMapper.toDomain(entity);
    }

//    @Override
//    public Participant saveWithBookingId(Participant participant, BookingId bookingId) {
//        ParticipantEntity entity = participantEntityMapper.toEntity(participant);
//        entity.setBookingId(bookingId.value());
//        ParticipantEntity savedEntity = jpaParticipantRepository.save(entity);
//        return participantEntityMapper.toDomain(savedEntity);
//    }

    @Override
    public Participant findById(ParticipantId id) {
        Optional<ParticipantEntity> entityOptional = jpaParticipantRepository.findById(id.value());

        if (entityOptional.isPresent()) {
            return participantEntityMapper.toDomain(entityOptional.get());
        }

        return new Participant();
    }

    @Override
    public List<Participant> findByBookingId(BookingId bookingId) {
        return jpaBookingRepository.findById(bookingId.value())
                .map(bookingEntity -> {
                    List<ParticipantEntity> entityList = jpaParticipantRepository.findAllById(bookingEntity.getParticipantIds());
                    return participantEntityMapper.toDomainList(entityList);
                })
                .orElse(List.of());
    }

    @Override
    public List<Participant> findAll() {
        List<ParticipantEntity> entityList = jpaParticipantRepository.findAll();
        return participantEntityMapper.toDomainList(entityList);
    }

    @Override
    public void delete(ParticipantId id) {
        jpaParticipantRepository.deleteById(id.value());
    }
}
