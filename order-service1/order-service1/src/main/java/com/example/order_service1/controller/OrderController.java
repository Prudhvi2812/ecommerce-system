package com.example.order_service1.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @GetMapping("/{userId}")
    public Map<String, Object> getOrders(@PathVariable Long userId) {

        return Map.of(
                "orderId", 101,
                "productName", "Laptop",
                "amount", 75000.0
        );
    }
}

