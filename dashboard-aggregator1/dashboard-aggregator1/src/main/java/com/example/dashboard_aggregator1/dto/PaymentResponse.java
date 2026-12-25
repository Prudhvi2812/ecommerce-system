package com.example.dashboard_aggregator1.dto;

public record PaymentResponse(
        Long paymentId,
        String status,
        Double amount
) {}
