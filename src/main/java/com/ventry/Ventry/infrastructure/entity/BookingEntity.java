package com.ventry.Ventry.infrastructure.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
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

    private boolean checkedIn;
    private boolean checkedOut;

    public BookingEntity(int numberOfParticipants, int numberOfPackages, BigDecimal participantsPrice,
            BigDecimal packagesPrice, String paymentMethod, LocalDateTime bookingDate, CustomerEntity customer,
            Long eventId, boolean checkedIn, boolean checkedOut) {
        this.numberOfParticipants = numberOfParticipants;
        this.numberOfPackages = numberOfPackages;
        this.participantsPrice = participantsPrice;
        this.packagesPrice = packagesPrice;
        this.paymentMethod = paymentMethod;
        this.bookingDate = bookingDate;
        this.customer = customer;
        this.eventId = eventId;
        this.checkedIn = checkedIn;
        this.checkedOut =checkedOut;
    }
}
