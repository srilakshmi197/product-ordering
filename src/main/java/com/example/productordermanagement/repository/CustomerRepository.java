package com.example.productordermanagement.repository;

import com.example.productordermanagement.model.Customer;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CustomerRepository extends MongoRepository<Customer, String> {
}
