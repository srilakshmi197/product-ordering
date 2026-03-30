package com.example.productordermanagement.service.impl;

import com.example.productordermanagement.dto.product.ProductRequest;
import com.example.productordermanagement.dto.product.ProductResponse;
import com.example.productordermanagement.exception.ResourceNotFoundException;
import com.example.productordermanagement.model.Product;
import com.example.productordermanagement.repository.ProductRepository;
import com.example.productordermanagement.service.ProductService;
import com.example.productordermanagement.util.MapperUtil;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private static final Logger log = LoggerFactory.getLogger(ProductServiceImpl.class);

    private final ProductRepository productRepository;

    @Override
    public ProductResponse createProduct(ProductRequest request) {
        log.info("Creating product with name: {}", request.getName());

        Product product = Product.builder()
                .name(request.getName())
                .type(request.getType())
                .category(request.getCategory())
                .price(request.getPrice())
                .status(request.getStatus())
                .description(request.getDescription())
                .build();

        return MapperUtil.toProductResponse(productRepository.save(product));
    }

    @Override
    public ProductResponse getProductById(String id) {
        log.info("Fetching product by id: {}", id);
        return MapperUtil.toProductResponse(findProductEntityById(id));
    }

    @Override
    public List<ProductResponse> getAllProducts() {
        log.info("Fetching all products");
        return productRepository.findAll()
                .stream()
                .map(MapperUtil::toProductResponse)
                .toList();
    }

    @Override
    public ProductResponse updateProduct(String id, ProductRequest request) {
        log.info("Updating product with id: {}", id);

        Product existingProduct = findProductEntityById(id);
        existingProduct.setName(request.getName());
        existingProduct.setType(request.getType());
        existingProduct.setCategory(request.getCategory());
        existingProduct.setPrice(request.getPrice());
        existingProduct.setStatus(request.getStatus());
        existingProduct.setDescription(request.getDescription());

        return MapperUtil.toProductResponse(productRepository.save(existingProduct));
    }

    @Override
    public void deleteProduct(String id) {
        log.info("Deleting product with id: {}", id);
        Product existingProduct = findProductEntityById(id);
        productRepository.delete(existingProduct);
    }

    private Product findProductEntityById(String id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
    }
}
