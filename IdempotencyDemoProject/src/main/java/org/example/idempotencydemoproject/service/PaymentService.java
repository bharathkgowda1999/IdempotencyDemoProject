package org.example.idempotencydemoproject.service;

import org.example.idempotencydemoproject.model.PaymentRequest;
import org.example.idempotencydemoproject.model.PaymentResponse;

public interface PaymentService {
    public PaymentResponse processPayment(String idempotencyKey,
                                          PaymentRequest request);
}
