package com.example.payment_service1.controller;



import com.example.payment_service1.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

private final PaymentService paymentService;


    @GetMapping("/{userId}")
    public Map<String, Object> getPayments(
            @PathVariable Long userId) throws InterruptedException {

        return paymentService.getPayments(userId);
    }
}

