package com.ventry.Ventry.infrastructure.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
public class BookingEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long eventId;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private CustomerEntity customer;

    private LocalDateTime bookingDate;
    private String paymentMethod;
    private int numberOfParticipants;
    private int numberOfPackages;

    private BigDecimal participantsPrice;
    private BigDecimal packagesPrice;

    public BookingEntity() {

    }

    public BookingEntity(int numberOfParticipants, int numberOfPackages, BigDecimal participantsPrice,
            BigDecimal packagesPrice, String paymentMethod, LocalDateTime bookingDate, CustomerEntity customer,
            Long eventId) {
        this.numberOfParticipants = numberOfParticipants;
        this.numberOfPackages = numberOfPackages;
        this.participantsPrice = participantsPrice;
        this.packagesPrice = packagesPrice;
        this.paymentMethod = paymentMethod;
        this.bookingDate = bookingDate;
        this.customer = customer;
        this.eventId = eventId;
    }

    // Getters

    public Long getId() {
        return id;
    }

    public Long getEventId() {
        return eventId;
    }

    public CustomerEntity getCustomer() {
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

    public void setId(Long id) {
        this.id = id;
    }

    public void setEventId(Long eventId) {
        this.eventId = eventId;
    }

    public void setCustomer(CustomerEntity customer) {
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
