package com.ventry.Ventry.infrastructure.repositoryImplementation;

import com.ventry.Ventry.domain.booking.BookingId;
import com.ventry.Ventry.domain.invoice.Invoice;
import com.ventry.Ventry.domain.invoice.InvoiceId;
import com.ventry.Ventry.domain.repository.InvoiceRepository;
import com.ventry.Ventry.infrastructure.entity.InvoiceEntity;
import com.ventry.Ventry.infrastructure.jpa.JPAInvoiceRepository;
import com.ventry.Ventry.infrastructure.mapper.InvoiceEntityMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class InvoiceRepositoryImplementation implements InvoiceRepository {

    private static final Logger logger = LoggerFactory.getLogger(InvoiceRepositoryImplementation.class);

    @Autowired
    private JPAInvoiceRepository jpaInvoiceRepository;

    @Autowired
    private InvoiceEntityMapper invoiceEntityMapper;

    @Override
    public Invoice save(Invoice invoice) {
        logger.info("Saving invoice for booking ID: {}", invoice.getBookingId());

        InvoiceEntity entity = invoiceEntityMapper.toEntity(invoice);
        InvoiceEntity savedEntity = jpaInvoiceRepository.save(entity);
        return invoiceEntityMapper.toDomain(savedEntity);
    }

    @Override
    public Invoice findById(InvoiceId id) {
        Optional<InvoiceEntity> entityOptional = jpaInvoiceRepository.findById(id.value());

        // Check if invoice is present
        if (entityOptional.isPresent()) {
            return invoiceEntityMapper.toDomain(entityOptional.get());
        }

        // Return null if the invoice does not exist
        return null;
    }

    @Override
    public List<Invoice> findAll() {
        return invoiceEntityMapper.toDomainList(jpaInvoiceRepository.findAll());
    }

    public Invoice findByBookingId(BookingId bookingId) {
        return invoiceEntityMapper.toDomain(jpaInvoiceRepository.findByBookingId(bookingId.value()));
    }
}