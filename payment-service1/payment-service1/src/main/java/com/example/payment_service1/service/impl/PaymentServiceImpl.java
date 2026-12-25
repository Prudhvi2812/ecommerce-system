package com.example.payment_service1.service.impl;

import com.example.payment_service1.service.PaymentService;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class PaymentServiceImpl implements PaymentService {

    private final AtomicInteger requestCount = new AtomicInteger(0);

    @Override
    public Map<String, Object> getPayments(Long userId) {

        int attempt = requestCount.incrementAndGet();

        System.out.println("Payment Service attempt: " + attempt);

//        if (attempt >= 1) {
//            throw new ResponseStatusException(
//                    HttpStatus.INTERNAL_SERVER_ERROR,
//                    "Simulated temporary failure"
//            );
//        }

        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(e);
        }

        return Map.of(
                "paymentId", 501,
                "status", "SUCCESS",
                "amount", 75000.0
        );
    }


}