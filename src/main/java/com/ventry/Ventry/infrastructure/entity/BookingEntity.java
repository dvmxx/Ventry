package com.ventry.Ventry.infrastructure.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
public class BookingEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String bookingNumber;

    @ManyToOne
    @JoinColumn(name = "event_id")
    private EventEntity eventEntity;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private CustomerEntity customerEntity;

    private Long bookingDate;
    private String paymentMethod;
    private int numberOfParticipants;
    private int numberOfPackages;

    private BigDecimal participantsPrice;
    private BigDecimal packagesPrice;

    // Constructors
    public BookingEntity() {

    }

    public BookingEntity(String bookingNumber, EventEntity eventEntity, CustomerEntity customerEntity, Long bookingDate,
                         String paymentMethod, int numberOfParticipants, int numberOfPackages, BigDecimal participantsPrice,
                         BigDecimal packagesPrice) {
        this.bookingNumber = bookingNumber;
        this.eventEntity = eventEntity;
        this.customerEntity = customerEntity;
        this.bookingDate = bookingDate;
        this.paymentMethod = paymentMethod;
        this.numberOfParticipants = numberOfParticipants;
        this.numberOfPackages = numberOfPackages;
        this.participantsPrice = participantsPrice;
        this.packagesPrice = packagesPrice;
    }

    // Getters

    public String getBookingNumber() {
        return bookingNumber;
    }

    public EventEntity getEventEntity() {
        return eventEntity;
    }

    public CustomerEntity getCustomerEntity() {
        return customerEntity;
    }

    public Long getBookingDate() {
        return bookingDate;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public int getNumberOfParticipants() {
        return numberOfParticipants;
    }

    public int getNumberOfPackages() {
        return numberOfPackages;
    }

    public BigDecimal getParticipantsPrice() {
        return participantsPrice;
    }

    public BigDecimal getPackagesPrice() {
        return packagesPrice;
    }

    public Long getId() {
        return id;
    }
}

