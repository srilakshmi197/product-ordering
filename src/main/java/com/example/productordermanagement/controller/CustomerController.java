package com.example.productordermanagement.controller;

import com.example.productordermanagement.dto.common.ApiResponse;
import com.example.productordermanagement.dto.customer.CustomerRequest;
import com.example.productordermanagement.dto.customer.CustomerResponse;
import com.example.productordermanagement.service.CustomerService;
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
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {

    private static final Logger log = LoggerFactory.getLogger(CustomerController.class);

    private final CustomerService customerService;

    @PostMapping
    public ResponseEntity<ApiResponse<CustomerResponse>> createCustomer(@Valid @RequestBody CustomerRequest request) {
        log.info("Received request to create customer");
        CustomerResponse response = customerService.createCustomer(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(buildResponse(HttpStatus.CREATED.value(), "Customer created successfully", response));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CustomerResponse>> getCustomerById(@PathVariable String id) {
        log.info("Received request to fetch customer by id: {}", id);
        return ResponseEntity.ok(buildResponse(HttpStatus.OK.value(), "Customer fetched successfully",
                customerService.getCustomerById(id)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<CustomerResponse>>> getAllCustomers() {
        log.info("Received request to fetch all customers");
        return ResponseEntity.ok(buildResponse(HttpStatus.OK.value(), "Customers fetched successfully",
                customerService.getAllCustomers()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CustomerResponse>> updateCustomer(@PathVariable String id,
                                                                        @Valid @RequestBody CustomerRequest request) {
        log.info("Received request to update customer by id: {}", id);
        return ResponseEntity.ok(buildResponse(HttpStatus.OK.value(), "Customer updated successfully",
                customerService.updateCustomer(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteCustomer(@PathVariable String id) {
        log.info("Received request to delete customer by id: {}", id);
        customerService.deleteCustomer(id);
        return ResponseEntity.ok(buildResponse(HttpStatus.OK.value(), "Customer deleted successfully", null));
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
