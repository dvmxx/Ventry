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
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class BookingRepositoryImplementation implements BookingRepository {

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

        // Map booking
        BookingEntity bookingEntity = bookingEntityMapper.toEntity(booking);

        // Fetch and set customer entity reference
        CustomerEntity customerEntity = jpaCustomerRepository.findById(booking.getCustomerId().value())
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + booking.getCustomerId().value()));
        bookingEntity.setCustomer(customerEntity);

        // Save booking entity and return domain mapped booking
        return bookingEntityMapper.toDomain(jpaBookingRepository.save(bookingEntity));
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
        List<ParticipantEntity> entityList = jpaParticipantRepository.findParticipantByBookingId(bookingId.value());

        return participantEntityMapper.toDomainList(entityList);
    }
    @Override
    public List<Booking> findCheckedInBookingByEventId(EventId eventId) {
        List<BookingEntity> entityList = jpaBookingRepository.findCheckedInBookingByEventId(eventId.value());

        return bookingEntityMapper.toDomainList(entityList);
    }

    @Override
    public List<Booking> findNotCheckedInBookingByEventId(EventId eventId) {
        List<BookingEntity> entityList = jpaBookingRepository.findNotCheckedInBookingByEventId(eventId.value());

        return  bookingEntityMapper.toDomainList(entityList);
    }

    @Override
    public int countParticipantsByBookingId(BookingId bookingId) {

        return jpaParticipantRepository.countParticipantsByBookingId(bookingId.value());
    }

    @Override
    public int countPresentParticipantsByBookingId(BookingId bookingId) {

        return jpaParticipantRepository.countPresentParticipantsByBookingId(bookingId.value());
    }

    @Override
    public void saveParticipants(List<Participant> participants) {
        List<ParticipantEntity> entityList = participantEntityMapper.toEntityList(participants);

        jpaParticipantRepository.saveAll(entityList);
    }
}
