package com.ventry.Ventry.domain.invoice;

import com.ventry.Ventry.domain.booking.BookingId;
import com.ventry.Ventry.domain.customer.CustomerId;
import com.ventry.Ventry.domain.payment.PaymentId;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Invoice {

    @EqualsAndHashCode.Include
    private InvoiceId id;

    private BookingId bookingId;
    private CustomerId customerId;
    private PaymentId paymentId;

    private String eventName;
    private LocalDateTime eventStartDate;
    private String eventLocation;

    private LocalDateTime issuedAt;

    private BigDecimal baseBookingAmount; // Price per booking per participant
    private BigDecimal additionalPackagesAmount; // Sum of packages
    private BigDecimal totalAmount;

    // Factory
    public static Invoice createFromBooking(
            BookingId bookingId,
            CustomerId customerId,
            String eventName,
            LocalDateTime startDate,
            String location,
            BigDecimal baseBookingAmount,
            BigDecimal additionalPackagesAmount,
            BigDecimal finalTotal) {
        Invoice invoice = new Invoice();
        invoice.bookingId = bookingId;
        invoice.customerId = customerId;
        invoice.issuedAt = LocalDateTime.now();

        invoice.eventName = eventName;
        invoice.eventStartDate = startDate;
        invoice.eventLocation = location;

        invoice.baseBookingAmount = baseBookingAmount;
        invoice.additionalPackagesAmount = additionalPackagesAmount;
        invoice.totalAmount = finalTotal;

        return invoice;
    }
}