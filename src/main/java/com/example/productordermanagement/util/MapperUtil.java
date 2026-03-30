package com.example.productordermanagement.util;

import com.example.productordermanagement.dto.customer.CustomerResponse;
import com.example.productordermanagement.dto.order.OrderResponse;
import com.example.productordermanagement.dto.order.OrderedProductResponse;
import com.example.productordermanagement.dto.product.ProductResponse;
import com.example.productordermanagement.model.Customer;
import com.example.productordermanagement.model.Order;
import com.example.productordermanagement.model.OrderedProduct;
import com.example.productordermanagement.model.Product;

import java.util.List;

public final class MapperUtil {

    private MapperUtil() {
    }

    public static CustomerResponse toCustomerResponse(Customer customer) {
        return CustomerResponse.builder()
                .id(customer.getId())
                .fullName(customer.getFullName())
                .email(customer.getEmail())
                .phone(customer.getPhone())
                .address(customer.getAddress())
                .build();
    }

    public static ProductResponse toProductResponse(Product product) {
        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .type(product.getType())
                .category(product.getCategory())
                .price(product.getPrice())
                .status(product.getStatus())
                .description(product.getDescription())
                .build();
    }

    public static OrderResponse toOrderResponse(Order order) {
        List<OrderedProductResponse> products = order.getOrderedProducts()
                .stream()
                .map(MapperUtil::toOrderedProductResponse)
                .toList();

        return OrderResponse.builder()
                .id(order.getId())
                .customerId(order.getCustomerId())
                .orderedProducts(products)
                .totalAmount(order.getTotalAmount())
                .orderStatus(order.getOrderStatus())
                .createdAt(order.getCreatedAt())
                .build();
    }

    private static OrderedProductResponse toOrderedProductResponse(OrderedProduct orderedProduct) {
        return OrderedProductResponse.builder()
                .productId(orderedProduct.getProductId())
                .name(orderedProduct.getName())
                .type(orderedProduct.getType())
                .category(orderedProduct.getCategory())
                .price(orderedProduct.getPrice())
                .build();
    }
}
