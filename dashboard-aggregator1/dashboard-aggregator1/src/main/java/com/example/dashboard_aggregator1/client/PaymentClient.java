package com.example.dashboard_aggregator1.client;

import com.example.dashboard_aggregator1.dto.PaymentResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class PaymentClient {
    private RestClient restClient;

    public PaymentClient(RestClient.Builder builder, @Value("${services.payment.url}") String url) {
        this.restClient = builder.baseUrl(url).build();
    }

    public PaymentResponse getPaymentDetails(Long userId) {
        return restClient.get().uri("/api/payments/{userId}", userId).retrieve().body(PaymentResponse.class);
    }
}
