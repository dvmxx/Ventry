package com.ventry.Ventry.domain.model;

import jakarta.persistence.*;

@Entity
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long _id;

    @ManyToOne
    @JoinColumn(name = "_event__id")
    private Event _event;

    @ManyToOne
    @JoinColumn(name = "_customer__id")
    private Customer _customer;

    private Long _bookingDate;
    private String _paymentMethod;
    private int _numberOfParticipants;

    public Customer get_customer() {
        return _customer;
    }

    public void set_customer(Customer _customer) {
        this._customer = _customer;
    }

    public Event get_event() {
        return _event;
    }

    public void set_event(Event _event) {
        this._event = _event;
    }

    public Booking() {

    }

    public Booking(Event event, Customer customer, Long bookingDate, String paymentMethod, int numberOfParticipants) {
        _event = event;
        _customer = customer;
        _bookingDate = bookingDate;
        _paymentMethod = paymentMethod;
        _numberOfParticipants = numberOfParticipants;
    }
}
