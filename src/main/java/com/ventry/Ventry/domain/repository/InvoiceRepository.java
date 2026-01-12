package com.ventry.Ventry.domain.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.ventry.Ventry.domain.booking.BookingId;
import com.ventry.Ventry.domain.invoice.Invoice;
import com.ventry.Ventry.domain.invoice.InvoiceId;

@Repository
public interface InvoiceRepository {
    Invoice save(Invoice invoice);

    Invoice findById(InvoiceId id);

    List<Invoice> findAll();

    Invoice findByBookingId(BookingId bookingId);
}
