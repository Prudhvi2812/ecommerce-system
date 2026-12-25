package com.example.dashboard_aggregator1.client;

import com.example.dashboard_aggregator1.dto.DeliveryResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class DeliveryClient {

    private RestClient restClient;

    public DeliveryClient(RestClient.Builder builder, @Value("${services.delivery.url}") String url) {
        this.restClient = builder.baseUrl(url).build();
    }

    public DeliveryResponse getDeliveryDetails(Long userId) {
        return restClient.get().uri("api/deliveries/{userId}", userId).retrieve().body(DeliveryResponse.class);

    }
}
