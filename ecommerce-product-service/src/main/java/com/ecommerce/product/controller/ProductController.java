package com.ecommerce.product.controller;

import com.ecommerce.product.dto.ProductDTO;
import com.ecommerce.product.dto.ProductPriceDTO;
import com.ecommerce.product.service.IProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

/**
 * Product Controller - REST API endpoints for product operations
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final IProductService productService;

    /**
     * GET /api/v1/products - Fetch all products
     * Used to display products on the frontend product listing page
     */
    @GetMapping
    public ResponseEntity<List<ProductDTO>> getAllProducts() {
        log.info("GET request: Fetch all products");
        List<ProductDTO> products = productService.getAllProducts();
        return ResponseEntity.ok(products);
    }

    /**
     * GET /api/v1/products/{productId} - Fetch a single product by ID
     */
    @GetMapping("/{productId}")
    public ResponseEntity<ProductDTO> getProductById(@PathVariable String productId) {
        log.info("GET request: Fetch product by id: {}", productId);
        ProductDTO product = productService.getProductById(productId);
        return ResponseEntity.ok(product);
    }

    /**
     * GET /api/v1/products/prices/all - Fetch all product prices
     * Retrieve price details of products
     */
    @GetMapping("/prices/all")
    public ResponseEntity<List<ProductPriceDTO>> getAllProductPrices() {
        log.info("GET request: Fetch all product prices");
        List<ProductPriceDTO> prices = productService.getAllProductPrices();
        return ResponseEntity.ok(prices);
    }

    /**
     * GET /api/v1/products/{productId}/price - Fetch product price by ID
     */
    @GetMapping("/{productId}/price")
    public ResponseEntity<ProductPriceDTO> getProductPrice(@PathVariable String productId) {
        log.info("GET request: Fetch product price for id: {}", productId);
        ProductPriceDTO price = productService.getProductPrice(productId);
        return ResponseEntity.ok(price);
    }

    /**
     * GET /api/v1/products/active/all - Fetch all active products
     */
    @GetMapping("/active/all")
    public ResponseEntity<List<ProductDTO>> getActiveProducts() {
        log.info("GET request: Fetch all active products");
        List<ProductDTO> products = productService.getActiveProducts();
        return ResponseEntity.ok(products);
    }

    /**
     * GET /api/v1/products/category/{category} - Fetch products by category
     */
    @GetMapping("/category/{category}")
    public ResponseEntity<List<ProductDTO>> getProductsByCategory(@PathVariable String category) {
        log.info("GET request: Fetch products for category: {}", category);
        List<ProductDTO> products = productService.getProductsByCategory(category);
        return ResponseEntity.ok(products);
    }

    /**
     * POST /api/v1/products - Create a new product
     */
    @PostMapping
    public ResponseEntity<ProductDTO> createProduct(@Valid @RequestBody ProductDTO productDTO) {
        log.info("POST request: Create new product: {}", productDTO.getProductName());
        ProductDTO createdProduct = productService.createProduct(productDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdProduct);
    }

    /**
     * PUT /api/v1/products/{productId} - Update an existing product
     */
    @PutMapping("/{productId}")
    public ResponseEntity<ProductDTO> updateProduct(
            @PathVariable String productId,
            @Valid @RequestBody ProductDTO productDTO) {
        log.info("PUT request: Update product with id: {}", productId);
        ProductDTO updatedProduct = productService.updateProduct(productId, productDTO);
        return ResponseEntity.ok(updatedProduct);
    }

    /**
     * DELETE /api/v1/products/{productId} - Delete a product
     * Delete a product from MongoDB using product ID
     */
    @DeleteMapping("/{productId}")
    public ResponseEntity<String> deleteProduct(@PathVariable String productId) {
        log.info("DELETE request: Delete product with id: {}", productId);
        productService.deleteProduct(productId);
        return ResponseEntity.ok("Product deleted successfully with id: " + productId);
    }
}
