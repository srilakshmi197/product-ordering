package com.example.productordermanagement.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderedProduct {

    private String productId;
    private String name;
    private ProductType type;
    private String category;
    private BigDecimal price;
}
