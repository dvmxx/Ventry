package com.ventry.Ventry.domain.booking;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Booking {

    private Long id;
    private Long eventId;
    private Customer customer;

    private LocalDateTime bookingDate;
    private String paymentMethod;
    private int numberOfParticipants;
    private int numberOfPackages;

    private BigDecimal participantsPrice;
    private BigDecimal packagesPrice;

    public Booking() {
    }

    public Booking(Long eventId, Customer customer, LocalDateTime bookingDate, String paymentMethod,
            int numberOfParticipants, int numberOfPackages, BigDecimal participantsPrice, BigDecimal packagesPrice) {
        this.eventId = eventId;
        this.customer = customer;
        this.bookingDate = bookingDate;
        this.paymentMethod = paymentMethod;
        this.numberOfParticipants = numberOfParticipants;
        this.numberOfPackages = numberOfPackages;
        this.participantsPrice = participantsPrice;
        this.packagesPrice = packagesPrice;
    }

    public boolean isEmpty() {
        return customer.getFirstName().isEmpty();
    }

    // Getters

    public Long getId() {
        return id;
    }

    public Long getEventId() {
        return eventId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public LocalDateTime getBookingDate() {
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

    // Setters

    public void setBookingNumber(Long id) {
        this.id = id;
    }

    public void setEventId(Long eventId) {
        this.eventId = eventId;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public void setBookingDate(LocalDateTime bookingDate) {
        this.bookingDate = bookingDate;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void setNumberOfParticipants(int numberOfParticipants) {
        this.numberOfParticipants = numberOfParticipants;
    }

    public void setNumberOfPackages(int numberOfPackages) {
        this.numberOfPackages = numberOfPackages;
    }

    public void setParticipantsPrice(BigDecimal participantsPrice) {
        this.participantsPrice = participantsPrice;
    }

    public void setPackagesPrice(BigDecimal packagesPrice) {
        this.packagesPrice = packagesPrice;
    }
}
