package com.ventry.Ventry.application.serviceImplementation;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ventry.Ventry.application.dto.booking.BookingDTO;
import com.ventry.Ventry.application.dto.invoice.InvoiceDTO;
import com.ventry.Ventry.application.mapper.InvoiceDtoMapper;
import com.ventry.Ventry.application.service.InvoiceService;
import com.ventry.Ventry.domain.booking.BookingId;
import com.ventry.Ventry.domain.customer.CustomerId;
import com.ventry.Ventry.domain.event.EventId;
import com.ventry.Ventry.domain.event.Event;
import com.ventry.Ventry.domain.invoice.Invoice;
import com.ventry.Ventry.domain.invoice.InvoiceId;
import com.ventry.Ventry.domain.repository.EventRepository;
import com.ventry.Ventry.domain.repository.InvoiceRepository;

@Service
public class InvoiceServiceImplementation implements InvoiceService {

    @Autowired
    private InvoiceRepository invoiceRepository;

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private InvoiceDtoMapper invoiceDtoMapper;

    @Override
    public InvoiceDTO createInvoice(BookingDTO bookingDto) {

        // Getting event information
        Event event = eventRepository.findEventById(new EventId(bookingDto.eventId()));
        String eventName = event.getName();
        LocalDateTime startDate = LocalDateTime.of(event.getStartDate(), event.getStartTime());
        String location = event.getLocation();

        Invoice invoice = Invoice.createFromBooking(
                new BookingId(bookingDto.id()),
                new CustomerId(bookingDto.customer().id()),
                eventName,
                startDate,
                location,
                bookingDto.bookingPrice(),
                bookingDto.packagesPrice(), bookingDto.totalPrice());

        return invoiceDtoMapper.toDto(invoiceRepository.save(invoice));
    }

    @Override
    public InvoiceDTO getInvoiceById(Long id) {
        return invoiceDtoMapper.toDto(invoiceRepository.findById(new InvoiceId(id)));
    }

    @Override
    public List<InvoiceDTO> getAllInvoices() {
        return invoiceDtoMapper.toDtoList(invoiceRepository.findAll());
    }

    @Override
    public InvoiceDTO getInvoiceByBookingId(Long bookingId) {
        return invoiceDtoMapper.toDto(invoiceRepository.findByBookingId(new BookingId(bookingId)));
    }
}
