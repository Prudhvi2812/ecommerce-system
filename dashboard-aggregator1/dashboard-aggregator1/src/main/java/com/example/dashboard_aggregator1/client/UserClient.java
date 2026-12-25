package com.example.dashboard_aggregator1.client;

import com.example.dashboard_aggregator1.dto.PaymentResponse;
import com.example.dashboard_aggregator1.dto.UserResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class UserClient {
    private RestClient restClient;

    public UserClient(RestClient.Builder builder, @Value("${services.user.url}") String url) {
        this.restClient = builder.baseUrl(url).build();
    }

    public UserResponse getUserDetails(Long userId) {
        return restClient.get().uri("/api/users/{userId}", userId).retrieve().body(UserResponse.class);
    }
}
