package com.example.dashboard_aggregator1.aggregator;

import com.example.dashboard_aggregator1.dto.DeliveryResponse;
import com.example.dashboard_aggregator1.dto.OrderResponse;
import com.example.dashboard_aggregator1.dto.PaymentResponse;
import com.example.dashboard_aggregator1.dto.UserResponse;

public record DashboardResponse(
        UserResponse user,
        OrderResponse order,
        PaymentResponse payment,
        DeliveryResponse delivery
) {}
