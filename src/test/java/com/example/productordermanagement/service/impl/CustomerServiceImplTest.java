package com.example.productordermanagement.service.impl;

import com.example.productordermanagement.dto.customer.CustomerRequest;
import com.example.productordermanagement.dto.customer.CustomerResponse;
import com.example.productordermanagement.exception.ResourceNotFoundException;
import com.example.productordermanagement.model.Customer;
import com.example.productordermanagement.repository.CustomerRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CustomerServiceImplTest {

    @Mock
    private CustomerRepository customerRepository;

    @InjectMocks
    private CustomerServiceImpl customerService;

    @Test
    void createCustomer_ShouldReturnCreatedCustomer() {
        CustomerRequest request = new CustomerRequest();
        request.setFullName("John Doe");
        request.setEmail("john@example.com");
        request.setPhone("9876543210");
        request.setAddress("Bengaluru");

        Customer savedCustomer = Customer.builder()
                .id("C1")
                .fullName(request.getFullName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .address(request.getAddress())
                .build();

        when(customerRepository.save(any(Customer.class))).thenReturn(savedCustomer);

        CustomerResponse response = customerService.createCustomer(request);

        assertNotNull(response);
        assertEquals("C1", response.getId());
        assertEquals("John Doe", response.getFullName());
        verify(customerRepository, times(1)).save(any(Customer.class));
    }

    @Test
    void getCustomerById_WhenCustomerExists_ShouldReturnCustomer() {
        Customer customer = Customer.builder()
                .id("C1")
                .fullName("John Doe")
                .email("john@example.com")
                .phone("9876543210")
                .address("Bengaluru")
                .build();

        when(customerRepository.findById("C1")).thenReturn(Optional.of(customer));

        CustomerResponse response = customerService.getCustomerById("C1");

        assertEquals("C1", response.getId());
        assertEquals("John Doe", response.getFullName());
    }

    @Test
    void getCustomerById_WhenCustomerDoesNotExist_ShouldThrowException() {
        when(customerRepository.findById("C1")).thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class,
                () -> customerService.getCustomerById("C1"));

        assertEquals("Customer not found with id: C1", exception.getMessage());
    }
}
