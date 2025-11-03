package com.ventry.Ventry.domain.model;

import jakarta.persistence.*;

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

    public Booking() {

    }

    public Booking(int numberOfParticipants, String paymentMethod, Long bookingDate, Customer customer, Event event) {
        this.numberOfParticipants = numberOfParticipants;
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
}

