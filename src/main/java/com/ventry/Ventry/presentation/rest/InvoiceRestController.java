package com.ventry.Ventry.presentation.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.ventry.Ventry.application.dto.invoice.InvoiceDTO;
import com.ventry.Ventry.application.service.InvoiceService;

@RestController
@RequestMapping("/api/invoice")
public class InvoiceRestController {

    @Autowired
    InvoiceService invoiceService;

    @GetMapping("/booking/{bookingId}")
    public InvoiceDTO getInvoiceForBooking(@PathVariable Long bookingId) {
        return invoiceService.getInvoiceByBookingId(bookingId);
    }

    @GetMapping("{id}")
    public InvoiceDTO getInvoiceById(@PathVariable Long id) {
        return invoiceService.getInvoiceById(id);
    }
}
