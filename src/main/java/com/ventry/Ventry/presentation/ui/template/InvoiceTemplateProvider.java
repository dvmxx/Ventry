package com.ventry.Ventry.presentation.ui.template;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.ventry.Ventry.application.dto.invoice.InvoiceDTO;
import com.ventry.Ventry.application.service.BookingService;
import com.ventry.Ventry.application.service.InvoiceService;

@Controller
@RequestMapping("/invoice")
public class InvoiceTemplateProvider {

    @Autowired
    InvoiceService invoiceService;

    @Autowired
    BookingService bookingService;

    @GetMapping("/booking/{bookingId}")
    public String getInvoiceForBooking(@PathVariable Long bookingId, Model model) {
        InvoiceDTO invoice = invoiceService.getInvoiceByBookingId(bookingId);
        model.addAttribute("invoice", invoice);
        if (invoice != null) {
            model.addAttribute("booking", bookingService.findBookingById(invoice.bookingId()));
        }
        return "invoice/invoice";
    }

    @GetMapping("{id}")
    public String showInvoice(@PathVariable Long id, Model model) {
        InvoiceDTO invoice = invoiceService.getInvoiceById(id);
        model.addAttribute("invoice", invoice);
        if (invoice != null) {
            model.addAttribute("booking", bookingService.findBookingById(invoice.bookingId()));
        }
        return "invoice/invoice";
    }
}
