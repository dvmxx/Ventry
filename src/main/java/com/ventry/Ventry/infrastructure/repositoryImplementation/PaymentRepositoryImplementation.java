package com.ventry.Ventry.infrastructure.repositoryImplementation;

import com.ventry.Ventry.domain.payment.Payment;
import com.ventry.Ventry.domain.payment.PaymentId;
import com.ventry.Ventry.domain.repository.PaymentRepository;
import com.ventry.Ventry.infrastructure.entity.PaymentEntity;
import com.ventry.Ventry.infrastructure.jpa.JPAPaymentRepository;
import com.ventry.Ventry.infrastructure.mapper.PaymentEntityMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class PaymentRepositoryImplementation implements PaymentRepository {

    @Autowired
    private JPAPaymentRepository jpaPaymentRepository;

    @Autowired
    private PaymentEntityMapper paymentEntityMapper;

    @Override
    public Payment save(Payment payment) {
        PaymentEntity paymentEntity = paymentEntityMapper.toEntity(payment);
        PaymentEntity savedEntity = jpaPaymentRepository.save(paymentEntity);
        return paymentEntityMapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Payment> findById(PaymentId paymentId) {
        return jpaPaymentRepository.findById(paymentId.value())
                .map(paymentEntityMapper::toDomain);
    }
}
