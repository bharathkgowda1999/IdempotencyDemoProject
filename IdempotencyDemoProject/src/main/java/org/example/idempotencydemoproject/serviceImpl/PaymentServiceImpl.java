package org.example.idempotencydemoproject.serviceImpl;

import org.example.idempotencydemoproject.model.PaymentRequest;
import org.example.idempotencydemoproject.model.PaymentResponse;
import org.example.idempotencydemoproject.service.PaymentService;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class PaymentServiceImpl implements PaymentService {
    // Stores processed requests
    private final Map<String, PaymentResponse> processedPayments = new ConcurrentHashMap<>();

    @Override
    public PaymentResponse processPayment(String idempotencyKey, PaymentRequest request) {

                // Check if request already processed
                if (processedPayments.containsKey(idempotencyKey)) {

                    System.out.println("Duplicate Request");

                    return processedPayments.get(idempotencyKey);
                }

                // Simulate payment processing
                System.out.println("Processing Payment...");

                PaymentResponse response =
                        new PaymentResponse("Payment Successful for "
                                + request.getCustomerName()
                                + " Amount : "
                                + request.getAmount());

                // Store response
                processedPayments.put(idempotencyKey, response);

                return response;
            }

        }


