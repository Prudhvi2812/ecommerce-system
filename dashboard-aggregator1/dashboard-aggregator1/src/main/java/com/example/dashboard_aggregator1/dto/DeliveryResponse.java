package com.example.dashboard_aggregator1.dto;

public record DeliveryResponse(
        Long deliveryId,
        String status,
        String expectedDelivery
) {}
