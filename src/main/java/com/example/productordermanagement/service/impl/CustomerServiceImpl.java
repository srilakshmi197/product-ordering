package com.example.productordermanagement.service.impl;

import com.example.productordermanagement.dto.customer.CustomerRequest;
import com.example.productordermanagement.dto.customer.CustomerResponse;
import com.example.productordermanagement.exception.ResourceNotFoundException;
import com.example.productordermanagement.model.Customer;
import com.example.productordermanagement.repository.CustomerRepository;
import com.example.productordermanagement.service.CustomerService;
import com.example.productordermanagement.util.MapperUtil;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private static final Logger log = LoggerFactory.getLogger(CustomerServiceImpl.class);

    private final CustomerRepository customerRepository;

    @Override
    public CustomerResponse createCustomer(CustomerRequest request) {
        log.info("Creating customer with email: {}", request.getEmail());

        Customer customer = Customer.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .address(request.getAddress())
                .build();

        return MapperUtil.toCustomerResponse(customerRepository.save(customer));
    }

    @Override
    public CustomerResponse getCustomerById(String id) {
        log.info("Fetching customer by id: {}", id);
        return MapperUtil.toCustomerResponse(findCustomerEntityById(id));
    }

    @Override
    public List<CustomerResponse> getAllCustomers() {
        log.info("Fetching all customers");
        return customerRepository.findAll()
                .stream()
                .map(MapperUtil::toCustomerResponse)
                .toList();
    }

    @Override
    public CustomerResponse updateCustomer(String id, CustomerRequest request) {
        log.info("Updating customer with id: {}", id);

        Customer existingCustomer = findCustomerEntityById(id);
        existingCustomer.setFullName(request.getFullName());
        existingCustomer.setEmail(request.getEmail());
        existingCustomer.setPhone(request.getPhone());
        existingCustomer.setAddress(request.getAddress());

        return MapperUtil.toCustomerResponse(customerRepository.save(existingCustomer));
    }

    @Override
    public void deleteCustomer(String id) {
        log.info("Deleting customer with id: {}", id);
        Customer existingCustomer = findCustomerEntityById(id);
        customerRepository.delete(existingCustomer);
    }

    private Customer findCustomerEntityById(String id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + id));
    }
}
