package com.example.dashboard_aggregator1.service;

import io.github.resilience4j.retry.RetryRegistry;
import io.github.resilience4j.retry.Retry;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class RetryEventLogger {
    public RetryEventLogger(RetryRegistry retryRegistry){
        Retry retry =retryRegistry.retry("paymentService");
        // A failed call triggered another attempt
        retry.getEventPublisher()
                .onRetry(event ->
                        log.warn("RETRY EVENT: {}", event)
                );

        // Payment call eventually succeeded
        retry.getEventPublisher()
                .onSuccess(event ->
                        log.info("SUCCESS EVENT: {}", event)
                );

        // All retry attempts failed
        retry.getEventPublisher()
                .onError(event ->
                        log.error("ERROR EVENT: {}", event)
                );

        // Exception was ignored by retry configuration
        retry.getEventPublisher()
                .onIgnoredError(event ->
                        log.warn("IGNORED ERROR EVENT: {}", event)
                );
    }
}