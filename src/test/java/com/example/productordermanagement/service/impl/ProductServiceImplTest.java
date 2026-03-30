package com.example.productordermanagement.service.impl;

import com.example.productordermanagement.dto.product.ProductRequest;
import com.example.productordermanagement.dto.product.ProductResponse;
import com.example.productordermanagement.exception.ResourceNotFoundException;
import com.example.productordermanagement.model.Product;
import com.example.productordermanagement.model.ProductStatus;
import com.example.productordermanagement.model.ProductType;
import com.example.productordermanagement.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceImplTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductServiceImpl productService;

    @Test
    void createProduct_ShouldReturnCreatedProduct() {
        ProductRequest request = new ProductRequest();
        request.setName("Premium Plan");
        request.setType(ProductType.PLAN);
        request.setCategory("Mobile");
        request.setPrice(new BigDecimal("799"));
        request.setStatus(ProductStatus.ACTIVE);
        request.setDescription("Plan description");

        Product savedProduct = Product.builder()
                .id("P1")
                .name(request.getName())
                .type(request.getType())
                .category(request.getCategory())
                .price(request.getPrice())
                .status(request.getStatus())
                .description(request.getDescription())
                .build();

        when(productRepository.save(any(Product.class))).thenReturn(savedProduct);

        ProductResponse response = productService.createProduct(request);

        assertNotNull(response);
        assertEquals("P1", response.getId());
        assertEquals(ProductType.PLAN, response.getType());
    }

    @Test
    void getProductById_WhenProductExists_ShouldReturnProduct() {
        Product product = Product.builder()
                .id("P1")
                .name("Premium Plan")
                .type(ProductType.PLAN)
                .category("Mobile")
                .price(new BigDecimal("799"))
                .status(ProductStatus.ACTIVE)
                .description("Plan description")
                .build();

        when(productRepository.findById("P1")).thenReturn(Optional.of(product));

        ProductResponse response = productService.getProductById("P1");

        assertEquals("P1", response.getId());
        assertEquals("Premium Plan", response.getName());
    }

    @Test
    void getProductById_WhenProductDoesNotExist_ShouldThrowException() {
        when(productRepository.findById("P1")).thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class,
                () -> productService.getProductById("P1"));

        assertEquals("Product not found with id: P1", exception.getMessage());
    }
}
