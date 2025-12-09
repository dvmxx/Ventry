package com.ventry.Ventry.application.serviceImplementation;

import com.ventry.Ventry.application.dto.payment.PaymentRequestDTO;
import com.ventry.Ventry.application.dto.payment.PaymentResponseDTO;
import com.ventry.Ventry.application.mapper.PaymentDtoMapper;
import com.ventry.Ventry.application.service.PaymentService;
import com.ventry.Ventry.domain.booking.BookingId;
import com.ventry.Ventry.domain.payment.Payment;
import com.ventry.Ventry.domain.repository.PaymentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Service
public class PaymentServiceImplementation implements PaymentService {

    private static final Logger logger = LoggerFactory.getLogger(PaymentServiceImplementation.class);

    @Value("${payment.service.url:http://localhost:8081/payment}")
    private String paymentServiceUrl;

    private final RestTemplate restTemplate;
    private final PaymentRepository paymentRepository;
    private final PaymentDtoMapper paymentDtoMapper;

    @Autowired
    public PaymentServiceImplementation(RestTemplate restTemplate, PaymentRepository paymentRepository, PaymentDtoMapper paymentDtoMapper) {
        this.restTemplate = restTemplate;
        this.paymentRepository = paymentRepository;
        this.paymentDtoMapper = paymentDtoMapper;
    }

    @Override
    public PaymentResponseDTO processPayment(PaymentRequestDTO paymentRequest) {
        Payment payment = new Payment(
                new BookingId(paymentRequest.bookingId()),
                paymentRequest.amount(),
                paymentRequest.paymentMethod()
        );
        paymentRepository.save(payment);

        try {
            logger.info("Processing payment: bookingId = {}, amount={}, method={}, customer={}",
                    paymentRequest.bookingId(),
                    paymentRequest.amount(),
                    paymentRequest.paymentMethod(),
                    paymentRequest.customerEmail());

            String paymentInfo = String.format("Payment: %.2f EUR via %s for %s (%s) - Booking #%d",
                    paymentRequest.amount(),
                    paymentRequest.paymentMethod(),
                    paymentRequest.customerEmail(),
                    paymentRequest.customerName(),
                    paymentRequest.bookingId());

            Boolean result = restTemplate.postForObject(
                    paymentServiceUrl,
                    paymentInfo,
                    Boolean.class
            );

            boolean success = result != null && result;

            if (success) {
                payment.markAsCompleted(payment.getTransactionId());
                logger.info("Payment successful: bookingId={}, transactionId={}, amount={}",
                        paymentRequest.bookingId(),
                        payment.getTransactionId(),
                        paymentRequest.amount());
            } else {
                payment.markAsFailed();
                logger.warn("Payment declined: bookingId={}, amount={}, customer={}",
                        paymentRequest.bookingId(),
                        paymentRequest.amount(),
                        paymentRequest.customerEmail());
            }
        } catch (RestClientException e) {
            payment.markAsFailed();
            logger.error("Payment service unavailable for bookingId={}: {}",
                    paymentRequest.bookingId(),
                    e.getMessage());
        }
        paymentRepository.save(payment);
        return paymentDtoMapper.toResponse(payment);
    }
}
