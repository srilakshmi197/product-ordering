package com.example.productordermanagement.repository;

import com.example.productordermanagement.model.Order;
import com.example.productordermanagement.model.OrderStatus;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface OrderRepository extends MongoRepository<Order, String> {
    List<Order> findByCustomerId(String customerId);
    List<Order> findByCustomerIdAndOrderStatusNot(String customerId, OrderStatus orderStatus);
}
