package com.ventry.Ventry.domain.model;

import com.ventry.Ventry.domain.model.Customer;
import com.ventry.Ventry.domain.model.Event;

import java.math.BigDecimal;

public class Booking {
    private String bookingNumber;
    private Event event;
    private Customer customer;
    private Long bookingDate;
    private String paymentMethod;
    private int numberOfParticipants;
    private int numberOfPackages;
    private BigDecimal participantsPrice;
    private BigDecimal packagesPrice;

    // Constructors
    public Booking(String bookingNumber, Event event, Customer customer, Long bookingDate, String paymentMethod,
                   int numberOfParticipants, int numberOfPackages, BigDecimal participantsPrice, BigDecimal packagesPrice) {
        this.bookingNumber = bookingNumber;
        this.event = event;
        this.customer = customer;
        this.bookingDate = bookingDate;
        this.paymentMethod = paymentMethod;
        this.numberOfParticipants = numberOfParticipants;
        this.numberOfPackages = numberOfPackages;
        this.participantsPrice = participantsPrice;
        this.packagesPrice = packagesPrice;
    }

    public Booking(){
        this.bookingNumber = "";
    }

    // Getters
    public String getBookingNumber() {
        return bookingNumber;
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

    // Business logic

    public boolean isEmpty() {
        return bookingNumber.isEmpty();
    }
}
