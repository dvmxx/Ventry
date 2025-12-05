package com.ventry.Ventry.domain.booking;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.ventry.Ventry.domain.customer.CustomerId;
import com.ventry.Ventry.domain.event.EventId;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Booking {

    @EqualsAndHashCode.Include
    private BookingId id;

    private EventId eventId;
    private CustomerId customerId;

    private LocalDateTime bookingDate;
    private String paymentMethod;
    private int numberOfParticipants;
    private int numberOfPackages;

    private BigDecimal participantsPrice;
    private BigDecimal packagesPrice;

    private boolean checkedIn;
    private boolean checkedOut;

    public Booking(EventId eventId, CustomerId customerId, LocalDateTime bookingDate, String paymentMethod,
            int numberOfParticipants, int numberOfPackages, BigDecimal participantsPrice, BigDecimal packagesPrice) {
        this.eventId = eventId;
        this.customerId = customerId;
        this.bookingDate = bookingDate;
        this.paymentMethod = paymentMethod;
        this.numberOfParticipants = numberOfParticipants;
        this.numberOfPackages = numberOfPackages;
        this.participantsPrice = participantsPrice;
        this.packagesPrice = packagesPrice;
        this.checkedIn = false;
        this.checkedOut = false;
    }

    public boolean isEmpty() {
        return customerId == null;
    }
}
