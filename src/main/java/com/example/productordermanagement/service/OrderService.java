package com.example.productordermanagement.service;

import com.example.productordermanagement.dto.order.OrderRequest;
import com.example.productordermanagement.dto.order.OrderResponse;

import java.util.List;

public interface OrderService {
    OrderResponse createOrder(OrderRequest request);
    OrderResponse getOrderById(String id);
    List<OrderResponse> getAllOrders();
    List<OrderResponse> getOrdersByCustomerId(String customerId);
    OrderResponse cancelOrder(String id);
}
