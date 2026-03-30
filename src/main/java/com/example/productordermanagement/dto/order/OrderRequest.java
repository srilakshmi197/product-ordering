package com.example.productordermanagement.dto.order;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

@Data
public class OrderRequest {

    @NotBlank(message = "Customer id is required")
    private String customerId;

    @NotEmpty(message = "At least one product id is required")
    private List<@NotBlank(message = "Product id cannot be blank") String> productIds;
}
