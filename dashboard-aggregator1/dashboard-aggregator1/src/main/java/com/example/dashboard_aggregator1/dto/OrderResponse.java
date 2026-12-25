package com.example.dashboard_aggregator1.dto;

public record OrderResponse(
        Long orderId,
        String productName,
        Double amount
) {}
