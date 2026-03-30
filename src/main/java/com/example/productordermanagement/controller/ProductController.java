package com.example.productordermanagement.controller;

import com.example.productordermanagement.dto.common.ApiResponse;
import com.example.productordermanagement.dto.product.ProductRequest;
import com.example.productordermanagement.dto.product.ProductResponse;
import com.example.productordermanagement.service.ProductService;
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
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private static final Logger log = LoggerFactory.getLogger(ProductController.class);

    private final ProductService productService;

    @PostMapping
    public ResponseEntity<ApiResponse<ProductResponse>> createProduct(@Valid @RequestBody ProductRequest request) {
        log.info("Received request to create product");
        ProductResponse response = productService.createProduct(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(buildResponse(HttpStatus.CREATED.value(), "Product created successfully", response));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductResponse>> getProductById(@PathVariable String id) {
        log.info("Received request to fetch product by id: {}", id);
        return ResponseEntity.ok(buildResponse(HttpStatus.OK.value(), "Product fetched successfully",
                productService.getProductById(id)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ProductResponse>>> getAllProducts() {
        log.info("Received request to fetch all products");
        return ResponseEntity.ok(buildResponse(HttpStatus.OK.value(), "Products fetched successfully",
                productService.getAllProducts()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductResponse>> updateProduct(@PathVariable String id,
                                                                      @Valid @RequestBody ProductRequest request) {
        log.info("Received request to update product by id: {}", id);
        return ResponseEntity.ok(buildResponse(HttpStatus.OK.value(), "Product updated successfully",
                productService.updateProduct(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteProduct(@PathVariable String id) {
        log.info("Received request to delete product by id: {}", id);
        productService.deleteProduct(id);
        return ResponseEntity.ok(buildResponse(HttpStatus.OK.value(), "Product deleted successfully", null));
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
