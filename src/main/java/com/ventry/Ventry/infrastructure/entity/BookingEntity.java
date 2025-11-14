package com.ventry.Ventry.infrastructure.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
public class BookingEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "event_id")
    private EventEntity event;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private CustomerEntity customer;

    private Long bookingDate;
    private String paymentMethod;
    private int numberOfParticipants;
    private int numberOfPackages;

    private BigDecimal participantsPrice;
    private BigDecimal packagesPrice;

    public BookingEntity() {

    }

    public BookingEntity(int numberOfParticipants, int numberOfPackages, BigDecimal participantsPrice,
            BigDecimal packagesPrice, String paymentMethod, Long bookingDate, CustomerEntity customer,
            EventEntity event) {
        this.numberOfParticipants = numberOfParticipants;
        this.numberOfPackages = numberOfPackages;
        this.participantsPrice = participantsPrice;
        this.packagesPrice = packagesPrice;
        this.paymentMethod = paymentMethod;
        this.bookingDate = bookingDate;
        this.customer = customer;
        this.event = event;
    }

    public Long getId() {
        return id;
    }

    public EventEntity getEvent() {
        return event;
    }

    public CustomerEntity getCustomer() {
        return customer;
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
}
