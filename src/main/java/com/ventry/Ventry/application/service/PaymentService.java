package com.ventry.Ventry.application.service;

import com.ventry.Ventry.application.dto.payment.PaymentRequestDTO;
import com.ventry.Ventry.application.dto.payment.PaymentResponseDTO;

public interface PaymentService {
    //processing payment through AdventurePay mock service
    //request: payment details including amount, method, and customer info
    //response: with transaction details and status
    PaymentResponseDTO processPayment(PaymentRequestDTO paymentRequest);
}
