package com.ecommerce.product.service;

import com.ecommerce.product.dto.ProductDTO;
import com.ecommerce.product.dto.ProductPriceDTO;

import java.util.List;

/**
 * Product Service Interface - defines business logic for product operations
 */
public interface IProductService {

    /**
     * Fetch all products
     */
    List<ProductDTO> getAllProducts();

    /**
     * Fetch product by ID
     */
    ProductDTO getProductById(String productId);

    /**
     * Fetch product prices for all products
     */
    List<ProductPriceDTO> getAllProductPrices();

    /**
     * Fetch price details for a specific product
     */
    ProductPriceDTO getProductPrice(String productId);

    /**
     * Create a new product
     */
    ProductDTO createProduct(ProductDTO productDTO);

    /**
     * Update an existing product
     */
    ProductDTO updateProduct(String productId, ProductDTO productDTO);

    /**
     * Delete a product
     */
    void deleteProduct(String productId);

    /**
     * Get active products
     */
    List<ProductDTO> getActiveProducts();

    /**
     * Get products by category
     */
    List<ProductDTO> getProductsByCategory(String category);
}
