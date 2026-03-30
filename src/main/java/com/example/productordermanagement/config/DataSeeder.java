package com.example.productordermanagement.config;

import com.example.productordermanagement.model.Customer;
import com.example.productordermanagement.model.Product;
import com.example.productordermanagement.model.ProductStatus;
import com.example.productordermanagement.model.ProductType;
import com.example.productordermanagement.repository.CustomerRepository;
import com.example.productordermanagement.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.List;

@Configuration
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataSeeder.class);

    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;

    @Override
    public void run(String... args) {
        if (customerRepository.count() == 0) {
            customerRepository.saveAll(List.of(
                    Customer.builder()
                            .fullName("Anita Sharma")
                            .email("anita.sharma@example.com")
                            .phone("9876543210")
                            .address("Bengaluru, India")
                            .build(),
                    Customer.builder()
                            .fullName("Rahul Verma")
                            .email("rahul.verma@example.com")
                            .phone("9876501234")
                            .address("Hyderabad, India")
                            .build()
            ));
            log.info("Sample customers seeded successfully");
        }

        if (productRepository.count() == 0) {
            productRepository.saveAll(List.of(
                    Product.builder()
                            .name("Premium Plan")
                            .type(ProductType.PLAN)
                            .category("Mobile")
                            .price(new BigDecimal("799.00"))
                            .status(ProductStatus.ACTIVE)
                            .description("Monthly premium mobile plan")
                            .build(),
                    Product.builder()
                            .name("Caller Tune")
                            .type(ProductType.VAS)
                            .category("Entertainment")
                            .price(new BigDecimal("49.00"))
                            .status(ProductStatus.ACTIVE)
                            .description("Value added service for caller tunes")
                            .build(),
                    Product.builder()
                            .name("International Roaming")
                            .type(ProductType.VAS)
                            .category("Travel")
                            .price(new BigDecimal("299.00"))
                            .status(ProductStatus.ACTIVE)
                            .description("Roaming pack for international travel")
                            .build()
            ));
            log.info("Sample products seeded successfully");
        }
    }
}
