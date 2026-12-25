package com.example.dashboard_aggregator1.service;

import com.example.dashboard_aggregator1.client.PaymentClient;
import com.example.dashboard_aggregator1.dto.PaymentResponse;
import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentRetryService {
    private final PaymentClient paymentClient;
    @Bulkhead(name = "paymentService", type = Bulkhead.Type.SEMAPHORE)
    @Retry(name = "paymentService")
    @CircuitBreaker(
            name = "paymentService",
            fallbackMethod = "paymentFallback"
    )
    public PaymentResponse getPaymentWithRetry(Long userId){
        log.info("Calling Payment Service");
        return paymentClient.getPaymentDetails(userId);
    }

    public PaymentResponse paymentFallback(
            Long userId,
            Throwable ex) {

        System.out.println("Payment fallback triggered: " + ex.getMessage());
        return new PaymentResponse(
                null,
                "PAYMENT SERVICE UNAVAILABLE",
                null
        );


    }
}
