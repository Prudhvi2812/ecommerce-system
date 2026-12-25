package com.example.dashboard_aggregator1.client;

import com.example.dashboard_aggregator1.dto.OrderResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class OrderClient {
    private final RestClient restClient;

    public OrderClient(RestClient.Builder builder, @Value("${services.order.url}") String orderUrl) {

        this.restClient = builder.baseUrl(orderUrl).build();
    }

    public OrderResponse getOrders(Long userId) {
        return restClient.get().uri("/api/orders/{userId}", userId).retrieve().body(OrderResponse.class);
    }
}
