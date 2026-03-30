package com.example.productordermanagement.service;

import com.example.productordermanagement.dto.product.ProductRequest;
import com.example.productordermanagement.dto.product.ProductResponse;

import java.util.List;

public interface ProductService {
    ProductResponse createProduct(ProductRequest request);
    ProductResponse getProductById(String id);
    List<ProductResponse> getAllProducts();
    ProductResponse updateProduct(String id, ProductRequest request);
    void deleteProduct(String id);
}
