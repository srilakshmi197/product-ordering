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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceImplTest {

    @Mock
    private OrderRepository orderRepository;
    @Mock
    private CustomerRepository customerRepository;
    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private OrderServiceImpl orderService;

    @Test
    void createOrder_WithPlanAndVas_ShouldCreateOrderSuccessfully() {
        OrderRequest request = new OrderRequest();
        request.setCustomerId("C1");
        request.setProductIds(List.of("P1", "P2"));

        Customer customer = Customer.builder().id("C1").fullName("John Doe").build();
        Product plan = Product.builder()
                .id("P1")
                .name("Premium Plan")
                .type(ProductType.PLAN)
                .category("Mobile")
                .price(new BigDecimal("799"))
                .status(ProductStatus.ACTIVE)
                .build();
        Product vas = Product.builder()
                .id("P2")
                .name("Caller Tune")
                .type(ProductType.VAS)
                .category("Entertainment")
                .price(new BigDecimal("49"))
                .status(ProductStatus.ACTIVE)
                .build();

        when(customerRepository.findById("C1")).thenReturn(Optional.of(customer));
        when(productRepository.findById("P1")).thenReturn(Optional.of(plan));
        when(productRepository.findById("P2")).thenReturn(Optional.of(vas));
        when(orderRepository.findByCustomerIdAndOrderStatusNot("C1", OrderStatus.CANCELLED)).thenReturn(List.of());
        when(orderRepository.save(any(Order.class))).thenAnswer(invocation -> {
            Order order = invocation.getArgument(0);
            order.setId("O1");
            order.setCreatedAt(Instant.now());
            return order;
        });

        OrderResponse response = orderService.createOrder(request);

        assertNotNull(response);
        assertEquals("O1", response.getId());
        assertEquals(new BigDecimal("848"), response.getTotalAmount());

        ArgumentCaptor<Order> orderCaptor = ArgumentCaptor.forClass(Order.class);
        verify(orderRepository).save(orderCaptor.capture());
        assertEquals(OrderStatus.CREATED, orderCaptor.getValue().getOrderStatus());
    }

    @Test
    void createOrder_WithOnlyVasAndNoActivePlan_ShouldThrowException() {
        OrderRequest request = new OrderRequest();
        request.setCustomerId("C1");
        request.setProductIds(List.of("P2"));

        Customer customer = Customer.builder().id("C1").build();
        Product vas = Product.builder()
                .id("P2")
                .name("Caller Tune")
                .type(ProductType.VAS)
                .category("Entertainment")
                .price(new BigDecimal("49"))
                .status(ProductStatus.ACTIVE)
                .build();

        when(customerRepository.findById("C1")).thenReturn(Optional.of(customer));
        when(productRepository.findById("P2")).thenReturn(Optional.of(vas));
        when(orderRepository.findByCustomerIdAndOrderStatusNot("C1", OrderStatus.CANCELLED)).thenReturn(List.of());

        BusinessValidationException exception = assertThrows(BusinessValidationException.class,
                () -> orderService.createOrder(request));

        assertEquals("A VAS product cannot be ordered without at least one PLAN product", exception.getMessage());
        verify(orderRepository, never()).save(any(Order.class));
    }

    @Test
    void createOrder_WhenCustomerAlreadyHasActivePlanAndNewPlanRequested_ShouldThrowException() {
        OrderRequest request = new OrderRequest();
        request.setCustomerId("C1");
        request.setProductIds(List.of("P1"));

        Customer customer = Customer.builder().id("C1").build();
        Product newPlan = Product.builder()
                .id("P1")
                .name("Premium Plan")
                .type(ProductType.PLAN)
                .category("Mobile")
                .price(new BigDecimal("799"))
                .status(ProductStatus.ACTIVE)
                .build();

        Order existingOrder = Order.builder()
                .id("O100")
                .customerId("C1")
                .orderStatus(OrderStatus.CREATED)
                .orderedProducts(List.of(
                        OrderedProduct.builder()
                                .productId("P0")
                                .name("Existing Plan")
                                .type(ProductType.PLAN)
                                .category("Mobile")
                                .price(new BigDecimal("699"))
                                .build()
                ))
                .build();

        when(customerRepository.findById("C1")).thenReturn(Optional.of(customer));
        when(productRepository.findById("P1")).thenReturn(Optional.of(newPlan));
        when(orderRepository.findByCustomerIdAndOrderStatusNot("C1", OrderStatus.CANCELLED)).thenReturn(List.of(existingOrder));

        BusinessValidationException exception = assertThrows(BusinessValidationException.class,
                () -> orderService.createOrder(request));

        assertEquals("Only one active PLAN is allowed per customer. Duplicate active plan purchase is blocked",
                exception.getMessage());
    }

    @Test
    void createOrder_WithSuspendedProduct_ShouldThrowException() {
        OrderRequest request = new OrderRequest();
        request.setCustomerId("C1");
        request.setProductIds(List.of("P3"));

        Customer customer = Customer.builder().id("C1").build();
        Product suspendedProduct = Product.builder()
                .id("P3")
                .name("Old Pack")
                .type(ProductType.VAS)
                .category("Legacy")
                .price(new BigDecimal("99"))
                .status(ProductStatus.SUSPENDED)
                .build();

        when(customerRepository.findById("C1")).thenReturn(Optional.of(customer));
        when(productRepository.findById("P3")).thenReturn(Optional.of(suspendedProduct));

        BusinessValidationException exception = assertThrows(BusinessValidationException.class,
                () -> orderService.createOrder(request));

        assertEquals("Suspended or terminated products cannot be ordered", exception.getMessage());
    }

    @Test
    void getOrderById_WhenOrderNotFound_ShouldThrowException() {
        when(orderRepository.findById("O1")).thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class,
                () -> orderService.getOrderById("O1"));

        assertEquals("Order not found with id: O1", exception.getMessage());
    }

    @Test
    void cancelOrder_WhenOrderAlreadyCancelled_ShouldThrowException() {
        Order order = Order.builder()
                .id("O1")
                .orderStatus(OrderStatus.CANCELLED)
                .build();

        when(orderRepository.findById("O1")).thenReturn(Optional.of(order));

        BusinessValidationException exception = assertThrows(BusinessValidationException.class,
                () -> orderService.cancelOrder("O1"));

        assertEquals("Order is already cancelled", exception.getMessage());
    }
}
