package com.example.dashboard_aggregator1.controller;

import com.example.dashboard_aggregator1.aggregator.DashboardAggregator;
import com.example.dashboard_aggregator1.aggregator.DashboardResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.CompletableFuture;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/dashboard")
public class DashboardController {
    private final DashboardAggregator dashboardAggregator;

    @GetMapping("/{userId}")
    public CompletableFuture<DashboardResponse> getDashboard(@PathVariable Long userId) {
        return dashboardAggregator.getDashboard(userId);
    }

}
