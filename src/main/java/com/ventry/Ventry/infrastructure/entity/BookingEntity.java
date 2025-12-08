package com.ventry.Ventry.infrastructure.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Table(name = "booking")
@Entity
public class BookingEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long eventId;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private CustomerEntity customer;

    @Column(name = "customer_id", insertable = false, updatable = false)
    private Long customerId;

    private LocalDateTime bookingDate;
    private String paymentMethod;
    private BigDecimal bookingPrice;

    @ElementCollection
    @CollectionTable(name = "booking_participant", joinColumns = @JoinColumn(name = "booking_id"))
    @Column(name = "participant_id")
    private List<Long> participantIds = new ArrayList<>();


    public BookingEntity(String paymentMethod, LocalDateTime bookingDate, CustomerEntity customer,
                         Long eventId, BigDecimal bookingPrice) {
        this.paymentMethod = paymentMethod;
        this.bookingDate = bookingDate;
        this.customer = customer;
        this.eventId = eventId;
        this.bookingPrice = bookingPrice;
    }
}
