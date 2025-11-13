package com.ventry.Ventry.infrastructure.adapter;

import com.ventry.Ventry.domain.booking.Booking;
import com.ventry.Ventry.domain.repository.BookingRepository;
import com.ventry.Ventry.infrastructure.entity.BookingEntity;
import com.ventry.Ventry.infrastructure.jpa.JPABookingRepository;
import com.ventry.Ventry.infrastructure.mapper.BookingEntityMapper;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class BookingRepositoryImplementation implements BookingRepository {

    @Autowired
    private JPABookingRepository jpaBookingRepository;
    @Autowired
    private BookingEntityMapper bookingEntityMapper;

    @Override
    public void save(Booking booking) {
        BookingEntity entity = bookingEntityMapper.toEntity(booking);
        jpaBookingRepository.save(entity);
    }
    @Override
    public Booking findByNumber(String bookingNumber) {

        Optional<BookingEntity> entity = jpaBookingRepository.findByBookingNumber(bookingNumber);

        if (entity.isEmpty()) {
            return new Booking();
        }
        else {
            return bookingEntityMapper.toDomain(entity.get());

        }
    }

    @Override
    public List<Booking> findAll() {

        List<BookingEntity> entityList = jpaBookingRepository.findAll();
        List<Booking> bookingList = new ArrayList<Booking>();

        for(BookingEntity entity : entityList) {
            bookingList.add(bookingEntityMapper.toDomain(entity));
        }

        return  bookingList;
    }

    @Override
    public int sumOfParticipantsByEventNumber(String eventNumber) {
        return jpaBookingRepository.sumParticipantsByEventNumber(eventNumber);
    }
}
