package com.ecommerce.product.service;

import com.ecommerce.product.dto.ProductDTO;
import com.ecommerce.product.dto.ProductPriceDTO;
import com.ecommerce.product.entity.Product;
import com.ecommerce.product.exception.ProductNotFoundException;
import com.ecommerce.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Product Service Implementation - implements business logic for product operations
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ProductService implements IProductService {

    private final ProductRepository productRepository;
    private final KafkaProducerService kafkaProducerService;

    /**
     * Fetch all products from database
     */
    @Override
    public List<ProductDTO> getAllProducts() {
        log.info("Fetching all products");
        List<Product> products = productRepository.findAll();
        return products.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Fetch product by ID
     */
    @Override
    public ProductDTO getProductById(String productId) {
        log.info("Fetching product with id: {}", productId);
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException(
                        "Product not found with id: " + productId));
        return convertToDTO(product);
    }

    /**
     * Fetch product prices for all products
     */
    @Override
    public List<ProductPriceDTO> getAllProductPrices() {
        log.info("Fetching all product prices");
        List<Product> products = productRepository.findAll();
        return products.stream()
                .map(this::convertToPriceDTO)
                .collect(Collectors.toList());
    }

    /**
     * Fetch price details for a specific product
     */
    @Override
    public ProductPriceDTO getProductPrice(String productId) {
        log.info("Fetching price for product with id: {}", productId);
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException(
                        "Product not found with id: " + productId));
        return convertToPriceDTO(product);
    }

    /**
     * Create a new product
     */
    @Override
    public ProductDTO createProduct(ProductDTO productDTO) {
        log.info("Creating new product: {}", productDTO.getProductName());
        Product product = convertToEntity(productDTO);
        product.setCreatedAt(LocalDateTime.now());
        product.setUpdatedAt(LocalDateTime.now());
        product.setActive(true);
        
        Product savedProduct = productRepository.save(product);
        log.info("Product created with id: {}", savedProduct.getId());
        return convertToDTO(savedProduct);
    }

    /**
     * Update an existing product
     */
    @Override
    public ProductDTO updateProduct(String productId, ProductDTO productDTO) {
        log.info("Updating product with id: {}", productId);
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException(
                        "Product not found with id: " + productId));

        // Update fields
        if (productDTO.getProductName() != null) {
            product.setProductName(productDTO.getProductName());
        }
        if (productDTO.getDescription() != null) {
            product.setDescription(productDTO.getDescription());
        }
        if (productDTO.getPrice() != null) {
            product.setPrice(productDTO.getPrice());
        }
        if (productDTO.getStockQuantity() != null) {
            product.setStockQuantity(productDTO.getStockQuantity());
        }
        if (productDTO.getCategory() != null) {
            product.setCategory(productDTO.getCategory());
        }
        if (productDTO.getImageUrl() != null) {
            product.setImageUrl(productDTO.getImageUrl());
        }
        if (productDTO.getActive() != null) {
            product.setActive(productDTO.getActive());
        }

        product.setUpdatedAt(LocalDateTime.now());
        Product updatedProduct = productRepository.save(product);
        log.info("Product updated successfully with id: {}", productId);
        return convertToDTO(updatedProduct);
    }

    /**
     * Delete a product and publish delete event to Kafka
     */
    @Override
    public void deleteProduct(String productId) {
        log.info("Deleting product with id: {}", productId);
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException(
                        "Product not found with id: " + productId));

        productRepository.deleteById(productId);
        log.info("Product deleted with id: {}", productId);

        // Publish delete event to Kafka
        try {
            kafkaProducerService.publishProductDeleteEvent(
                    productId,
                    product.getProductName()
            );
        } catch (Exception e) {
            log.error("Failed to publish product delete event to Kafka", e);
            // Don't throw exception if Kafka fails, product is already deleted
        }
    }

    /**
     * Get all active products
     */
    @Override
    public List<ProductDTO> getActiveProducts() {
        log.info("Fetching all active products");
        List<Product> products = productRepository.findByActiveTrue();
        return products.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Get products by category
     */
    @Override
    public List<ProductDTO> getProductsByCategory(String category) {
        log.info("Fetching products for category: {}", category);
        List<Product> products = productRepository.findByCategory(category);
        return products.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Convert Product entity to ProductDTO
     */
    private ProductDTO convertToDTO(Product product) {
        return ProductDTO.builder()
                .id(product.getId())
                .productName(product.getProductName())
                .description(product.getDescription())
                .price(product.getPrice())
                .stockQuantity(product.getStockQuantity())
                .category(product.getCategory())
                .sku(product.getSku())
                .active(product.getActive())
                .createdAt(product.getCreatedAt())
                .updatedAt(product.getUpdatedAt())
                .imageUrl(product.getImageUrl())
                .build();
    }

    /**
     * Convert Product entity to ProductPriceDTO
     */
    private ProductPriceDTO convertToPriceDTO(Product product) {
        return ProductPriceDTO.builder()
                .id(product.getId())
                .productName(product.getProductName())
                .price(product.getPrice())
                .stockQuantity(product.getStockQuantity())
                .sku(product.getSku())
                .build();
    }

    /**
     * Convert ProductDTO to Product entity
     */
    private Product convertToEntity(ProductDTO productDTO) {
        return Product.builder()
                .id(productDTO.getId())
                .productName(productDTO.getProductName())
                .description(productDTO.getDescription())
                .price(productDTO.getPrice())
                .stockQuantity(productDTO.getStockQuantity())
                .category(productDTO.getCategory())
                .sku(productDTO.getSku())
                .active(productDTO.getActive())
                .imageUrl(productDTO.getImageUrl())
                .build();
    }
}
