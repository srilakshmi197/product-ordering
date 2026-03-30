package com.example.productordermanagement.dto.product;

import com.example.productordermanagement.model.ProductStatus;
import com.example.productordermanagement.model.ProductType;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class ProductResponse {
    private String id;
    private String name;
    private ProductType type;
    private String category;
    private BigDecimal price;
    private ProductStatus status;
    private String description;
}
