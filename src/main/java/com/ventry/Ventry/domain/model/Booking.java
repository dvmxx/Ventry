package com.ventry.Ventry.domain.model;

import com.ventry.Ventry.domain.model.Customer;
import com.ventry.Ventry.domain.model.Event;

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
