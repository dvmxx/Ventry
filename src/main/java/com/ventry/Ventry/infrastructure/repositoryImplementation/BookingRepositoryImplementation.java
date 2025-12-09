package com.ventry.Ventry.infrastructure.repositoryImplementation;

import com.ventry.Ventry.domain.booking.Booking;
import com.ventry.Ventry.domain.booking.BookingId;
import com.ventry.Ventry.domain.booking.Participant;
import com.ventry.Ventry.domain.event.EventId;
import com.ventry.Ventry.domain.repository.BookingRepository;
import com.ventry.Ventry.infrastructure.entity.BookingEntity;
import com.ventry.Ventry.infrastructure.entity.CustomerEntity;
import com.ventry.Ventry.infrastructure.entity.ParticipantEntity;
import com.ventry.Ventry.infrastructure.jpa.JPABookingRepository;
import com.ventry.Ventry.infrastructure.jpa.JPACustomerRepository;
import com.ventry.Ventry.infrastructure.jpa.JPAParticipantRepository;
import com.ventry.Ventry.infrastructure.mapper.BookingEntityMapper;
import com.ventry.Ventry.infrastructure.mapper.ParticipantEntityMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class BookingRepositoryImplementation implements BookingRepository {

    private static final Logger logger = LoggerFactory.getLogger(BookingRepositoryImplementation.class);

    @Autowired
    JPABookingRepository jpaBookingRepository;

    @Autowired
    JPACustomerRepository jpaCustomerRepository;

    @Autowired
    JPAParticipantRepository jpaParticipantRepository;

    @Autowired
    BookingEntityMapper bookingEntityMapper;

    @Autowired
    ParticipantEntityMapper participantEntityMapper;

    @Override
    public Booking saveBooking(Booking booking) {
        logger.info("saveBooking called - incoming customerId: {}",
                booking.getCustomerId() != null ? booking.getCustomerId().value() : "NULL");

        // Map booking
        BookingEntity bookingEntity = bookingEntityMapper.toEntity(booking);
        logger.info("After toEntity - entity customerId field: {}", bookingEntity.getCustomerId());

        // Fetch and set customer entity reference
        CustomerEntity customerEntity = jpaCustomerRepository.findById(booking.getCustomerId().value())
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + booking.getCustomerId().value()));
        bookingEntity.setCustomer(customerEntity);
        logger.info("Set customer entity with ID: {}", customerEntity.getId());

        // Set participant IDs
        List<Long> participantIds = booking.getParticipants().stream()
                .map(id -> id.value())
                .collect(Collectors.toList());
        bookingEntity.setParticipantIds(participantIds);

        // Save booking entity
        BookingEntity savedEntity = jpaBookingRepository.save(bookingEntity);
        logger.info("After save - savedEntity customerId field: {}", savedEntity.getCustomerId());

        jpaBookingRepository.flush();
        logger.info("After flush - savedEntity customerId field: {}", savedEntity.getCustomerId());

        // Reload from database to get the customerId field populated
        BookingEntity reloadedEntity = jpaBookingRepository.findById(savedEntity.getId())
                .orElseThrow(() -> new RuntimeException("Failed to reload saved booking"));
        logger.info("After reload - reloadedEntity customerId field: {}", reloadedEntity.getCustomerId());

        Booking result = bookingEntityMapper.toDomain(reloadedEntity);
        logger.info("After toDomain - result customerId: {}",
                result.getCustomerId() != null ? result.getCustomerId().value() : "NULL");

        return result;
    }

    @Override
    public Booking findBookingById(com.ventry.Ventry.domain.booking.BookingId bookingId) {
        Optional<BookingEntity> entityOptional = jpaBookingRepository.findById(bookingId.value());

        // Checking if booking is present
        if (entityOptional.isPresent()) {
            return bookingEntityMapper.toDomain(entityOptional.get());
        }

        // Returns an empty object if the booking does not exist
        return new Booking();
    }

    @Override
    public List<Booking> findAllBookings() {
        List<BookingEntity> entityList = jpaBookingRepository.findAll();

        return entityList.stream().map(entity -> bookingEntityMapper.toDomain(entity)).collect(Collectors.toList());
    }

    @Override
    public List<Booking> findBookingByEventId(com.ventry.Ventry.domain.event.EventId eventId) {
        List<BookingEntity> entityList = jpaBookingRepository.findBookingByEventId(eventId.value());

        return bookingEntityMapper.toDomainList(entityList);
    }

    @Override
    public List<Participant> findParticipantByBookingId(com.ventry.Ventry.domain.booking.BookingId bookingId) {
        return jpaBookingRepository.findById(bookingId.value())
                .map(bookingEntity -> {
                    List<ParticipantEntity> entityList = jpaParticipantRepository.findAllById(bookingEntity.getParticipantIds());
                    return participantEntityMapper.toDomainList(entityList);
                })
                .orElse(List.of());
    }
    @Override
    public List<Booking> findCheckedInBookingByEventId(EventId eventId) {
        List<BookingEntity> entityList = jpaBookingRepository.findBookingByEventId(eventId.value());
        List<Booking> bookingList = bookingEntityMapper.toDomainList(entityList);
        return bookingList.stream()
                .filter(booking -> {
                    List<Participant> participants = findParticipantByBookingId(booking.getId());
                    if (participants.isEmpty()) {
                        return false;
                    }
                    return participants.stream().allMatch(p -> p.getCheckedInAt() != null);
                })
                .collect(Collectors.toList());
    }

    @Override
    public List<Booking> findNotCheckedInBookingByEventId(EventId eventId) {
        List<BookingEntity> entityList = jpaBookingRepository.findBookingByEventId(eventId.value());
        List<Booking> bookingList = bookingEntityMapper.toDomainList(entityList);
        return bookingList.stream()
                .filter(booking -> {
                    List<Participant> participants = findParticipantByBookingId(booking.getId());
                    if (participants.isEmpty()) {
                        return true;
                    }
                    return participants.stream().anyMatch(p -> p.getCheckedInAt() == null);
                })
                .collect(Collectors.toList());
    }

    @Override
    public int countParticipantsByBookingId(BookingId bookingId) {
        return jpaBookingRepository.findById(bookingId.value())
                .map(bookingEntity -> bookingEntity.getParticipantIds().size())
                .orElse(0);
    }

    @Override
    public int countPresentParticipantsByBookingId(BookingId bookingId) {
        return jpaBookingRepository.findById(bookingId.value())
                .map(bookingEntity -> {
                    int count = 0;
                    for (Long participantId : bookingEntity.getParticipantIds()) {
                        ParticipantEntity participant = jpaParticipantRepository.findById(participantId).orElse(null);
                        if (participant != null && participant.getCheckedInAt() != null) {
                            count++;
                        }
                    }
                    return count;
                })
                .orElse(0);
    }

    @Override
    public void saveParticipants(List<Participant> participants) {
        List<ParticipantEntity> entityList = participantEntityMapper.toEntityList(participants);

        jpaParticipantRepository.saveAll(entityList);
    }
}
