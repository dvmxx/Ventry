package com.ventry.Ventry.application.service;

import java.util.List;

import com.ventry.Ventry.application.dto.booking.BookingDTO;
import com.ventry.Ventry.application.dto.invoice.InvoiceDTO;

public interface InvoiceService {
    public InvoiceDTO createInvoice(BookingDTO bookingDto);

    public InvoiceDTO getInvoiceById(Long id);

    public InvoiceDTO getInvoiceByBookingId(Long bookingId);

    public List<InvoiceDTO> getAllInvoices();
}
