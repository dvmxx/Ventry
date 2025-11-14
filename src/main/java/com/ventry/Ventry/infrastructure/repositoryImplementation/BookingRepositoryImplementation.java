package com.ventry.Ventry.infrastructure.repositoryImplementation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.ventry.Ventry.domain.booking.Booking;
import com.ventry.Ventry.domain.repository.BookingRepository;
import com.ventry.Ventry.infrastructure.jpa.JPABookingRepository;
import com.ventry.Ventry.infrastructure.jpa.JPACustomerRepository;

@Repository
public class BookingRepositoryImplementation implements BookingRepository {

    @Autowired
    JPABookingRepository jpaBookingRepository;

    @Autowired
    JPACustomerRepository jpaCustomerRepository;

    @Override
    public Booking saveBooking(Booking booking) {

        // Mapping to entity
        // Save customer

        return booking;
    }

    @Override
    public Booking findBookingById(Long bookingId) {

        // Mapping

        return new Booking();
    }
}
