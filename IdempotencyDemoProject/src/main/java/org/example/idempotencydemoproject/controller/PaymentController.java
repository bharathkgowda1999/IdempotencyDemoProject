package org.example.idempotencydemoproject.controller;

import org.example.idempotencydemoproject.model.PaymentRequest;
import org.example.idempotencydemoproject.model.PaymentResponse;
import org.example.idempotencydemoproject.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping
    public PaymentResponse pay(
            @RequestHeader("Idempotency-Key") String key,
            @RequestBody PaymentRequest request) {

        return paymentService.processPayment(key, request);
    }

}
