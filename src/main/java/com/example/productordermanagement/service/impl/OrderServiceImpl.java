package com.example.productordermanagement.service.impl;

import com.example.productordermanagement.dto.order.OrderRequest;
import com.example.productordermanagement.dto.order.OrderResponse;
import com.example.productordermanagement.exception.BusinessValidationException;
import com.example.productordermanagement.exception.ResourceNotFoundException;
import com.example.productordermanagement.model.Customer;
import com.example.productordermanagement.model.Order;
import com.example.productordermanagement.model.OrderStatus;
import com.example.productordermanagement.model.OrderedProduct;
import com.example.productordermanagement.model.Product;
import com.example.productordermanagement.model.ProductStatus;
import com.example.productordermanagement.model.ProductType;
import com.example.productordermanagement.repository.CustomerRepository;
import com.example.productordermanagement.repository.OrderRepository;
import com.example.productordermanagement.repository.ProductRepository;
import com.example.productordermanagement.service.OrderService;
import com.example.productordermanagement.util.MapperUtil;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private static final Logger log = LoggerFactory.getLogger(OrderServiceImpl.class);

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;

    @Override
    public OrderResponse createOrder(OrderRequest request) {
        log.info("Creating order for customer id: {}", request.getCustomerId());

        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + request.getCustomerId()));

        List<Product> products = request.getProductIds()
                .stream()
                .map(this::getProductById)
                .toList();

        validateProducts(products);
        validatePlanAndVasRules(customer.getId(), products);

        List<OrderedProduct> orderedProducts = products.stream()
                .map(this::toOrderedProduct)
                .toList();

        BigDecimal totalAmount = products.stream()
                .map(Product::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Order order = Order.builder()
                .customerId(customer.getId())
                .orderedProducts(orderedProducts)
                .totalAmount(totalAmount)
                .orderStatus(OrderStatus.CREATED)
                .createdAt(Instant.now())
                .build();

        Order savedOrder = orderRepository.save(order);
        log.info("Order created successfully with id: {}", savedOrder.getId());
        return MapperUtil.toOrderResponse(savedOrder);
    }

    @Override
    public OrderResponse getOrderById(String id) {
        log.info("Fetching order by id: {}", id);
        return MapperUtil.toOrderResponse(findOrderEntityById(id));
    }

    @Override
    public List<OrderResponse> getAllOrders() {
        log.info("Fetching all orders");
        return orderRepository.findAll()
                .stream()
                .map(MapperUtil::toOrderResponse)
                .toList();
    }

    @Override
    public List<OrderResponse> getOrdersByCustomerId(String customerId) {
        log.info("Fetching orders for customer id: {}", customerId);
        if (!customerRepository.existsById(customerId)) {
            throw new ResourceNotFoundException("Customer not found with id: " + customerId);
        }
        return orderRepository.findByCustomerId(customerId)
                .stream()
                .map(MapperUtil::toOrderResponse)
                .toList();
    }

    @Override
    public OrderResponse cancelOrder(String id) {
        log.info("Cancelling order with id: {}", id);
        Order order = findOrderEntityById(id);

        if (order.getOrderStatus() == OrderStatus.CANCELLED) {
            throw new BusinessValidationException("Order is already cancelled");
        }

        order.setOrderStatus(OrderStatus.CANCELLED);
        Order updatedOrder = orderRepository.save(order);
        return MapperUtil.toOrderResponse(updatedOrder);
    }

    private void validateProducts(List<Product> products) {
        boolean hasInvalidProduct = products.stream()
                .anyMatch(product -> product.getStatus() == ProductStatus.SUSPENDED || product.getStatus() == ProductStatus.TERMINATED);

        if (hasInvalidProduct) {
            throw new BusinessValidationException("Suspended or terminated products cannot be ordered");
        }
    }

    private void validatePlanAndVasRules(String customerId, List<Product> products) {
        boolean containsPlan = products.stream().anyMatch(product -> product.getType() == ProductType.PLAN);
        boolean containsVas = products.stream().anyMatch(product -> product.getType() == ProductType.VAS);
        boolean customerAlreadyHasActivePlan = hasActivePlan(customerId);

        if (containsVas && !containsPlan && !customerAlreadyHasActivePlan) {
            throw new BusinessValidationException("A VAS product cannot be ordered without at least one PLAN product");
        }

        if (containsPlan && customerAlreadyHasActivePlan) {
            throw new BusinessValidationException("Only one active PLAN is allowed per customer. Duplicate active plan purchase is blocked");
        }

        long planCountInSameRequest = products.stream()
                .filter(product -> product.getType() == ProductType.PLAN)
                .count();

        if (planCountInSameRequest > 1) {
            throw new BusinessValidationException("Only one PLAN product can be purchased in a single order");
        }
    }

    private boolean hasActivePlan(String customerId) {
        List<Order> customerOrders = orderRepository.findByCustomerIdAndOrderStatusNot(customerId, OrderStatus.CANCELLED);

        return customerOrders.stream()
                .flatMap(order -> order.getOrderedProducts().stream())
                .anyMatch(orderedProduct -> orderedProduct.getType() == ProductType.PLAN);
    }

    private Product getProductById(String productId) {
        return productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + productId));
    }

    private Order findOrderEntityById(String id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));
    }

    private OrderedProduct toOrderedProduct(Product product) {
        return OrderedProduct.builder()
                .productId(product.getId())
                .name(product.getName())
                .type(product.getType())
                .category(product.getCategory())
                .price(product.getPrice())
                .build();
    }
}
