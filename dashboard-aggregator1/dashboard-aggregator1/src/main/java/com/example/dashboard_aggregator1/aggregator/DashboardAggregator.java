package com.example.dashboard_aggregator1.aggregator;

import com.example.dashboard_aggregator1.client.DeliveryClient;
import com.example.dashboard_aggregator1.client.OrderClient;
import com.example.dashboard_aggregator1.client.PaymentClient;
import com.example.dashboard_aggregator1.client.UserClient;
import com.example.dashboard_aggregator1.dto.DeliveryResponse;
import com.example.dashboard_aggregator1.dto.OrderResponse;
import com.example.dashboard_aggregator1.dto.PaymentResponse;
import com.example.dashboard_aggregator1.dto.UserResponse;
import com.example.dashboard_aggregator1.service.PaymentRetryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClientResponseException;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@RequiredArgsConstructor
@Service
@Slf4j
public class DashboardAggregator {
    private final OrderClient orderClient;
    private final UserClient userClient;
    private final DeliveryClient deliveryClient;
    private final PaymentClient paymentClient;
    private final PaymentRetryService paymentRetryService;
    @Qualifier("dashboardExecutor")
    private final Executor dashboardExecutor;


    public CompletableFuture<DashboardResponse> getDashboard(Long userId) {
        CompletableFuture<OrderResponse> orderFuture = CompletableFuture.supplyAsync(() -> {

            log.info("Calling Order Service | Thread: {}",
                    Thread.currentThread().getName());

            long start = System.currentTimeMillis();

            OrderResponse response = orderClient.getOrders(userId);

            log.info("Order Service took {} ms",
                    System.currentTimeMillis() - start);

            log.info("Order Service completed | Thread: {}",
                    Thread.currentThread().getName());

            return response;

        }, dashboardExecutor);
        CompletableFuture<UserResponse> userFuture = CompletableFuture.supplyAsync(() -> {
            log.info("Calling User Service | Thread: {}",
                    Thread.currentThread().getName());
            long start = System.currentTimeMillis();
            UserResponse response = userClient.getUserDetails(userId);
            log.info("User Service took {} ms",
                    System.currentTimeMillis() - start);
            log.info("User Service completed | Thread: {}",
                    Thread.currentThread().getName());
            return response;
        }, dashboardExecutor);
        CompletableFuture<DeliveryResponse> deliveryFuture = CompletableFuture.supplyAsync(() -> {
            log.info("Calling Delivery Service | Thread: {}",
                    Thread.currentThread().getName());
            long start = System.currentTimeMillis();
            DeliveryResponse response = deliveryClient.getDeliveryDetails(userId);
            log.info("Delivery Service took {} ms",
                    System.currentTimeMillis() - start);
            log.info("Delivery Service completed | Thread: {}",
                    Thread.currentThread().getName());
            return response;
        }, dashboardExecutor);
//        CompletableFuture<PaymentResponse> paymentFuture = CompletableFuture.supplyAsync(() -> paymentClient.getPaymentDetails(userId)).orTimeout(3, TimeUnit.SECONDS).exceptionally(exception -> {
//
//            Throwable cause = exception;
//
//            while (cause.getCause() != null) {
//                cause = cause.getCause();
//            }
//
//            if (cause instanceof TimeoutException) {
//                return new PaymentResponse(null, "UNAVAILABLE DUE TO TimeOut", null
//
//                );
//            }
//
//            return new PaymentResponse(null, "UNAVAILABLE", null
//
//            );
//
////
//        });

        CompletableFuture<PaymentResponse> paymentFuture =
                CompletableFuture.supplyAsync(
                        () -> {
                            log.info("Calling Payment Service | Thread: {}",
                                    Thread.currentThread().getName());
                            long start = System.currentTimeMillis();
                            PaymentResponse response = paymentRetryService.getPaymentWithRetry(userId);
                            log.info("Payment Service took {} ms",
                                    System.currentTimeMillis() - start);
                            log.info("Payment Service completed | Thread: {}",
                                    Thread.currentThread().getName());
                            return response;
                        }, dashboardExecutor
                ).exceptionally(exception -> {

                    log.error("Payment Service unavailable", exception);

                    return new PaymentResponse(
                            null,
                            "UNAVAILABLE Payment service is currently unavailable.",
                            null

                    );
                });

        return CompletableFuture.allOf(orderFuture, userFuture, deliveryFuture, paymentFuture).thenApply(ignored -> new DashboardResponse(userFuture.join(), orderFuture.join(), paymentFuture.join(), deliveryFuture.join()));

    }

//    private PaymentResponse getPaymentWithRetry(Long userId){
//        int maxAttempts=4;
//        Long delay=1000L;
//        for(int attempt=1;attempt<=maxAttempts;attempt++){
//            try{
//                log.info("Calling Payment Service. Attempt:{}",attempt);
//                return paymentClient.getPaymentDetails(userId);
//            }
//            catch (RestClientResponseException | ResourceAccessException exception){
//                // Retry only server errors and connection failures.
//                if (exception instanceof RestClientResponseException response
//                        && !response.getStatusCode().is5xxServerError()) {
//                    throw exception;
//                }
//
//                if (attempt == maxAttempts) {
//                    log.error("Payment Service failed after {} attempts",
//                            maxAttempts, exception);
//                    throw exception;
//                }
//
//                log.warn("Payment retry failed attempt {} after {} ms",attempt,delay);
//                try{
//                    Thread.sleep(delay);
//                }
//                catch (InterruptedException interruptedException){
//                        Thread.currentThread().interrupt();
//                    throw new IllegalStateException(
//                            "Payment retry interrupted", interruptedException);
//                }
//                delay*=2;
//            }
//        }
//        throw new IllegalStateException("Payment retry exhausted");
//    }


}
