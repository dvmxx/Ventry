package com.ventry.Ventry.domain.repository;

import com.ventry.Ventry.domain.payment.Payment;
import com.ventry.Ventry.domain.payment.PaymentId;

import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PaymentRepository {

    Payment save(Payment payment);

    Optional<Payment> findById(PaymentId paymentId);
}
