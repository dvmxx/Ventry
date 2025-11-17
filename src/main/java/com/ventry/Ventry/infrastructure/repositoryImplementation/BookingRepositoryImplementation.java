package com.ventry.Ventry.infrastructure.repositoryImplementation;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.ventry.Ventry.domain.booking.Booking;
import com.ventry.Ventry.domain.booking.Customer;
import com.ventry.Ventry.domain.repository.BookingRepository;
import com.ventry.Ventry.infrastructure.entity.BookingEntity;
import com.ventry.Ventry.infrastructure.entity.CustomerEntity;
import com.ventry.Ventry.infrastructure.jpa.JPABookingRepository;
import com.ventry.Ventry.infrastructure.jpa.JPACustomerRepository;
import com.ventry.Ventry.infrastructure.mapper.BookingEntityMapper;
import com.ventry.Ventry.infrastructure.mapper.CustomerEntityMapper;

@Repository
public class BookingRepositoryImplementation implements BookingRepository {

    @Autowired
    JPABookingRepository jpaBookingRepository;

    @Autowired
    JPACustomerRepository jpaCustomerRepository;

    @Autowired
    BookingEntityMapper bookingEntityMapper;

    @Autowired
    CustomerEntityMapper customerEntityMapper;

    @Override
    public Booking saveBooking(Booking booking) {

        // Save customer so the reference can be made
        Customer customer = booking.getCustomer();
        CustomerEntity customerEntity = jpaCustomerRepository.save(customerEntityMapper.toEntity(customer));

        // Map booking
        BookingEntity bookingEntity = bookingEntityMapper.toEntity(booking);

        // Set customer entity as reference in the booking entity
        bookingEntity.setCustomer(customerEntity);

        // Save booking entity and return domain mapped booking
        return bookingEntityMapper.toDomain(jpaBookingRepository.save(bookingEntity));
    }

    @Override
    public Booking findBookingById(Long bookingId) {
        Optional<BookingEntity> entityOptional = jpaBookingRepository.findById(bookingId);

        // Checking if booking is present
        if (entityOptional.isPresent()) {
            return bookingEntityMapper.toDomain(entityOptional.get());
        }

        // Returns an empty object if the booking does not exist
        return new Booking();
    }
}
