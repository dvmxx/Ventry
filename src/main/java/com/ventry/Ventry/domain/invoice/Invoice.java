package com.ventry.Ventry.domain.invoice;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.ventry.Ventry.domain.booking.BookingId;
import com.ventry.Ventry.domain.event.EventId;
import com.ventry.Ventry.domain.payment.PaymentId;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Invoice {

    @EqualsAndHashCode.Include
    private InvoiceId id;

    BookingId bookingId;
    EventId eventId;

    public Invoice(BookingId bookingId, EventId eventId) {
        this.eventId = eventId;
        this.bookingId = bookingId;
    }
}
