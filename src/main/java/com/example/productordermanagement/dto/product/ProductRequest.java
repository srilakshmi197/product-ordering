package com.example.productordermanagement.dto.product;

import com.example.productordermanagement.model.ProductStatus;
import com.example.productordermanagement.model.ProductType;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductRequest {

    @NotBlank(message = "Product name is required")
    private String name;

    @NotNull(message = "Product type is required")
    private ProductType type;

    @NotBlank(message = "Product category is required")
    private String category;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than zero")
    private BigDecimal price;

    @NotNull(message = "Product status is required")
    private ProductStatus status;

    @NotBlank(message = "Description is required")
    private String description;
}
