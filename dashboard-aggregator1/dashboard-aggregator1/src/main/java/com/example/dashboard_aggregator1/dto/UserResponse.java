package com.example.dashboard_aggregator1.dto;

public record UserResponse(
        Long userId,
        String name,
        String email
) {}
