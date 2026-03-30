package com.example.productordermanagement.dto.order;

import com.example.productordermanagement.model.ProductType;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class OrderedProductResponse {
    private String productId;
    private String name;
    private ProductType type;
    private String category;
    private BigDecimal price;
}
