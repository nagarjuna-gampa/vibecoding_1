package com.ecommerce.product.repository;

import com.ecommerce.product.entity.Product;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Product Repository - handles database operations for Product entity
 */
@Repository
public interface ProductRepository extends MongoRepository<Product, String> {

    /**
     * Find product by SKU
     */
    Optional<Product> findBySku(String sku);

    /**
     * Find all active products
     */
    List<Product> findByActiveTrue();

    /**
     * Find products by category
     */
    List<Product> findByCategory(String category);

    /**
     * Find products by category and active status
     */
    List<Product> findByCategoryAndActiveTrue(String category);

    /**
     * Custom query to find products with stock greater than 0
     */
    @Query("{ 'stockQuantity': { $gt: 0 } }")
    List<Product> findProductsInStock();
}
