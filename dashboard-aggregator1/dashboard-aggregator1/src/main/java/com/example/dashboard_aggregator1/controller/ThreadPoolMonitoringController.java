package com.example.dashboard_aggregator1.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/thread-pool")
public class ThreadPoolMonitoringController {
    @Qualifier("dashboardExecutor")
    private final ThreadPoolTaskExecutor executor;

    @GetMapping("/metrics")
    public Map<String, Object> getThreadPoolMetrics() {

        ThreadPoolExecutor pool = executor.getThreadPoolExecutor();

        return Map.of(
                "activeThreads", pool.getActiveCount(),
                "currentPoolSize", pool.getPoolSize(),
                "corePoolSize", pool.getCorePoolSize(),
                "maximumPoolSize", pool.getMaximumPoolSize(),
                "queueSize", pool.getQueue().size(),
                "remainingQueueCapacity", pool.getQueue().remainingCapacity(),
                "completedTasks", pool.getCompletedTaskCount(),
                "totalTasks", pool.getTaskCount()
        );
    }
}

