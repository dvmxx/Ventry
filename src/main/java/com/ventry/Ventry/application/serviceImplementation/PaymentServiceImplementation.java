package com.ventry.Ventry.application.serviceImplementation;

import com.ventry.Ventry.application.dto.payment.PaymentRequestDTO;
import com.ventry.Ventry.application.dto.payment.PaymentResponseDTO;
import com.ventry.Ventry.application.service.PaymentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class PaymentServiceImplementation implements PaymentService {

    private static final Logger logger = LoggerFactory.getLogger(PaymentServiceImplementation.class);

    @Value("${payment.service.url:http://localhost:8081/payment}")
    private String paymentServiceUrl;

    private final RestTemplate restTemplate;

    @Autowired
    public PaymentServiceImplementation(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public PaymentResponseDTO processPayment(PaymentRequestDTO paymentRequest) {
        try {
            logger.info("Processing payment: bookingId = {}, amount={}, method={}, customer={}",
                    paymentRequest.bookingId(),
                    paymentRequest.amount(),
                    paymentRequest.paymentMethod(),
                    paymentRequest.customerEmail());

            //AdventurePay accepts any String payload
            String paymentInfo = String.format("Payment: %.2f EUR via %s for %s (%s) - Booking #%d",
                    paymentRequest.amount(),
                    paymentRequest.paymentMethod(),
                    paymentRequest.customerEmail(),
                    paymentRequest.customerName(),
                    paymentRequest.bookingId());

            //Call AdventurePay
            //expected: boolean (true = success, false = declined)
            Boolean result = restTemplate.postForObject(
                    paymentServiceUrl,
                    paymentInfo,
                    Boolean.class
            );

            boolean success = result != null && result;

            //generate transaction id
            String transactionId = "TRANSACTION-" + UUID.randomUUID().toString().substring(0,8).toUpperCase();

            if (success) {
                logger.info("Payment successful: bookingId={}, transactionId={}, amount={}",
                        paymentRequest.bookingId(),
                        transactionId,
                        paymentRequest.amount());

                return new PaymentResponseDTO(
                        transactionId,
                        PaymentResponseDTO.PaymentStatus.SUCCESS,
                        "Payment processed successfully",
                        LocalDateTime.now());
            } else {
                logger.warn("Payment declined: bookingId={}, amount={}, customer={}",
                        paymentRequest.bookingId(),
                        paymentRequest.amount(),
                        paymentRequest.customerEmail());

                return new PaymentResponseDTO(transactionId,
                        PaymentResponseDTO.PaymentStatus.DECLINED,
                        "Payment declined by payment service",
                        LocalDateTime.now()
                );
            }
        } catch (RestClientException e) {
            logger.error("Payment service unavailable for bookingId={}: {}",
                    paymentRequest.bookingId(),
                    e.getMessage());

            return new PaymentResponseDTO(
                    null,
                    PaymentResponseDTO.PaymentStatus.FAILED,
                    "Payment service unavailable: " + e.getMessage(),
                    LocalDateTime.now()
            );
        }
    }
}
