package com.example.productordermanagement.service;

import com.example.productordermanagement.dto.customer.CustomerRequest;
import com.example.productordermanagement.dto.customer.CustomerResponse;

import java.util.List;

public interface CustomerService {
    CustomerResponse createCustomer(CustomerRequest request);
    CustomerResponse getCustomerById(String id);
    List<CustomerResponse> getAllCustomers();
    CustomerResponse updateCustomer(String id, CustomerRequest request);
    void deleteCustomer(String id);
}
