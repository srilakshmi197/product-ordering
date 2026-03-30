package com.example.productordermanagement.controller;

import com.example.productordermanagement.dto.common.ApiResponse;
import com.example.productordermanagement.dto.order.OrderRequest;
import com.example.productordermanagement.dto.order.OrderResponse;
import com.example.productordermanagement.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private static final Logger log = LoggerFactory.getLogger(OrderController.class);

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<ApiResponse<OrderResponse>> createOrder(@Valid @RequestBody OrderRequest request) {
        log.info("Received request to create order");
        OrderResponse response = orderService.createOrder(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(buildResponse(HttpStatus.CREATED.value(), "Order created successfully", response));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<OrderResponse>> getOrderById(@PathVariable String id) {
        log.info("Received request to fetch order by id: {}", id);
        return ResponseEntity.ok(buildResponse(HttpStatus.OK.value(), "Order fetched successfully",
                orderService.getOrderById(id)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<OrderResponse>>> getAllOrders() {
        log.info("Received request to fetch all orders");
        return ResponseEntity.ok(buildResponse(HttpStatus.OK.value(), "Orders fetched successfully",
                orderService.getAllOrders()));
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<ApiResponse<List<OrderResponse>>> getOrdersByCustomerId(@PathVariable String customerId) {
        log.info("Received request to fetch orders by customer id: {}", customerId);
        return ResponseEntity.ok(buildResponse(HttpStatus.OK.value(), "Customer orders fetched successfully",
                orderService.getOrdersByCustomerId(customerId)));
    }

    @PutMapping("/{id}/cancel")
    public ResponseEntity<ApiResponse<OrderResponse>> cancelOrder(@PathVariable String id) {
        log.info("Received request to cancel order by id: {}", id);
        return ResponseEntity.ok(buildResponse(HttpStatus.OK.value(), "Order cancelled successfully",
                orderService.cancelOrder(id)));
    }

    private <T> ApiResponse<T> buildResponse(int status, String message, T data) {
        return ApiResponse.<T>builder()
                .timestamp(Instant.now())
                .status(status)
                .message(message)
                .data(data)
                .build();
    }
}
