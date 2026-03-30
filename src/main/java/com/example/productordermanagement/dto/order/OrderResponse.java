package com.example.productordermanagement.dto.order;

import com.example.productordermanagement.model.OrderStatus;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Data
@Builder
public class OrderResponse {
    private String id;
    private String customerId;
    private List<OrderedProductResponse> orderedProducts;
    private BigDecimal totalAmount;
    private OrderStatus orderStatus;
    private Instant createdAt;
}
