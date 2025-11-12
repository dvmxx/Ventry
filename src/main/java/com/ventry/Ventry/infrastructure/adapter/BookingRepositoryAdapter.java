package com.ventry.Ventry.infrastructure.adapter;

import com.ventry.Ventry.domain.model.Booking;
import com.ventry.Ventry.domain.repository.BookingRepository;
import com.ventry.Ventry.infrastructure.entity.BookingEntity;
import com.ventry.Ventry.infrastructure.jpa.JPABookingRepository;
import com.ventry.Ventry.infrastructure.mapper.BookingEntityMapper;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;

public class BookingRepositoryAdapter implements BookingRepository {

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

        BookingEntity entity = jpaBookingRepository.findByBookingNumber(bookingNumber);
        return bookingEntityMapper.toDomain(entity);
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
