package com.ventry.Ventry.infrastructure.jpa;

import org.springframework.stereotype.Repository;

import com.ventry.Ventry.infrastructure.entity.InvoiceEntity;

import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface JPAInvoiceRepository extends JpaRepository<InvoiceEntity, Long> {
    public InvoiceEntity findByBookingId(Long bookingId);
}
