package com.ventry.Ventry.infrastructure.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@Table(name = "invoice")
@Entity
public class InvoiceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "booking_id")
    private BookingEntity booking;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private CustomerEntity customer;

    private Long paymentId;

    @Column(nullable = false)
    private String eventName;

    private LocalDate eventStartDate;

    private String eventLocation;

    @Column(nullable = false)
    private LocalDateTime issuedAt;

    @Column(precision = 19, scale = 2)
    private BigDecimal baseBookingAmount;

    @Column(precision = 19, scale = 2)
    private BigDecimal additionalPackagesAmount;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal totalAmount;

    public InvoiceEntity(BookingEntity booking, CustomerEntity customer, String eventName,
            LocalDate eventStartDate, String eventLocation, BigDecimal baseBookingAmount,
            BigDecimal additionalPackagesAmount, BigDecimal totalAmount) {
        this.booking = booking;
        this.customer = customer;
        this.eventName = eventName;
        this.eventStartDate = eventStartDate;
        this.eventLocation = eventLocation;
        this.baseBookingAmount = baseBookingAmount;
        this.additionalPackagesAmount = additionalPackagesAmount;
        this.totalAmount = totalAmount;
        this.issuedAt = LocalDateTime.now();
    }
}