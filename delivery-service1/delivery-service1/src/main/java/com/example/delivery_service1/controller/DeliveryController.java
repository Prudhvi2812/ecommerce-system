package com.example.delivery_service1.controller;



import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/deliveries")
public class DeliveryController {

    @GetMapping("/{userId}")
    public Map<String, Object> getDelivery(
            @PathVariable Long userId) {

        return Map.of(
                "deliveryId", 701,
                "status", "IN_TRANSIT",
                "expectedDelivery", "2026-12-18"
        );
    }
}

