package com.example.payment_service1.service;

import java.util.Map;

public interface PaymentService {
    Map<String, Object> getPayments(Long userId);
}
