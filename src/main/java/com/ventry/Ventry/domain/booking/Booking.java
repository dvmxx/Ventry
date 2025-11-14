package com.ventry.Ventry.domain.booking;

import com.ventry.Ventry.domain.booking.Customer;
import com.ventry.Ventry.domain.event.Event;

import java.math.BigDecimal;

public class Booking {

    private Event event;
    private Customer customer;

    private Long bookingDate;
    private String paymentMethod;
    private int numberOfParticipants;
    private int numberOfPackages;

    private BigDecimal participantsPrice;
    private BigDecimal packagesPrice;
}
