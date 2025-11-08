package com.ventry.Ventry.domain.model;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "event_id")
    private Event event;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    private Long bookingDate;
    private String paymentMethod;
    private int numberOfParticipants;
    private int numberOfPackages;

    private BigDecimal participantsPrice;
    private BigDecimal packagesPrice;

    public Booking() {

    }

    public Booking(int numberOfParticipants, int numberOfPackages, BigDecimal participantsPrice, BigDecimal packagesPrice, String paymentMethod, Long bookingDate, Customer customer, Event event) {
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

    public Event getEvent() {
        return event;
    }

    public Customer getCustomer() {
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

