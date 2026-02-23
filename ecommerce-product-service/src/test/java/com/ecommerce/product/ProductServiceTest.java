package com.ecommerce.product;

import com.ecommerce.product.dto.ProductDTO;
import com.ecommerce.product.dto.ProductPriceDTO;
import com.ecommerce.product.entity.Product;
import com.ecommerce.product.exception.ProductNotFoundException;
import com.ecommerce.product.repository.ProductRepository;
import com.ecommerce.product.service.KafkaProducerService;
import com.ecommerce.product.service.ProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

/**
 * Unit Tests for ProductService
 */
@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private KafkaProducerService kafkaProducerService;

    @InjectMocks
    private ProductService productService;

    private Product product;
    private ProductDTO productDTO;

    @BeforeEach
    void setUp() {
        product = Product.builder()
                .id("507f1f77bcf86cd799439011")
                .productName("Laptop")
                .description("High-performance laptop")
                .price(new BigDecimal("1299.99"))
                .stockQuantity(50)
                .category("Electronics")
                .sku("LAPTOP001")
                .active(true)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .imageUrl("https://example.com/laptop.jpg")
                .build();

        productDTO = ProductDTO.builder()
                .id("507f1f77bcf86cd799439011")
                .productName("Laptop")
                .description("High-performance laptop")
                .price(new BigDecimal("1299.99"))
                .stockQuantity(50)
                .category("Electronics")
                .sku("LAPTOP001")
                .active(true)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .imageUrl("https://example.com/laptop.jpg")
                .build();
    }

    @Test
    void testGetAllProducts() {
        // Arrange
        List<Product> products = Arrays.asList(product);
        when(productRepository.findAll()).thenReturn(products);

        // Act
        List<ProductDTO> result = productService.getAllProducts();

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Laptop", result.get(0).getProductName());
        verify(productRepository, times(1)).findAll();
    }

    @Test
    void testGetProductById_Success() {
        // Arrange
        when(productRepository.findById("507f1f77bcf86cd799439011"))
                .thenReturn(Optional.of(product));

        // Act
        ProductDTO result = productService.getProductById("507f1f77bcf86cd799439011");

        // Assert
        assertNotNull(result);
        assertEquals("Laptop", result.getProductName());
        assertEquals(new BigDecimal("1299.99"), result.getPrice());
        verify(productRepository, times(1)).findById("507f1f77bcf86cd799439011");
    }

    @Test
    void testGetProductById_NotFound() {
        // Arrange
        when(productRepository.findById(anyString()))
                .thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(ProductNotFoundException.class, () ->
                productService.getProductById("invalid-id")
        );
        verify(productRepository, times(1)).findById("invalid-id");
    }

    @Test
    void testGetAllProductPrices() {
        // Arrange
        List<Product> products = Arrays.asList(product);
        when(productRepository.findAll()).thenReturn(products);

        // Act
        List<ProductPriceDTO> result = productService.getAllProductPrices();

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Laptop", result.get(0).getProductName());
        assertEquals(new BigDecimal("1299.99"), result.get(0).getPrice());
    }

    @Test
    void testGetProductPrice_Success() {
        // Arrange
        when(productRepository.findById("507f1f77bcf86cd799439011"))
                .thenReturn(Optional.of(product));

        // Act
        ProductPriceDTO result = productService.getProductPrice("507f1f77bcf86cd799439011");

        // Assert
        assertNotNull(result);
        assertEquals("Laptop", result.getProductName());
        assertEquals(new BigDecimal("1299.99"), result.getPrice());
        assertEquals(50, result.getStockQuantity());
    }

    @Test
    void testCreateProduct() {
        // Arrange
        when(productRepository.save(any(Product.class))).thenReturn(product);

        // Act
        ProductDTO result = productService.createProduct(productDTO);

        // Assert
        assertNotNull(result);
        assertEquals("Laptop", result.getProductName());
        verify(productRepository, times(1)).save(any(Product.class));
    }

    @Test
    void testUpdateProduct_Success() {
        // Arrange
        ProductDTO updateDTO = new ProductDTO();
        updateDTO.setProductName("Updated Laptop");
        updateDTO.setPrice(new BigDecimal("1499.99"));

        Product updatedProduct = product;
        updatedProduct.setProductName("Updated Laptop");
        updatedProduct.setPrice(new BigDecimal("1499.99"));

        when(productRepository.findById("507f1f77bcf86cd799439011"))
                .thenReturn(Optional.of(product));
        when(productRepository.save(any(Product.class))).thenReturn(updatedProduct);

        // Act
        ProductDTO result = productService.updateProduct("507f1f77bcf86cd799439011", updateDTO);

        // Assert
        assertNotNull(result);
        assertEquals("Updated Laptop", result.getProductName());
        assertEquals(new BigDecimal("1499.99"), result.getPrice());
    }

    @Test
    void testDeleteProduct_Success() {
        // Arrange
        when(productRepository.findById("507f1f77bcf86cd799439011"))
                .thenReturn(Optional.of(product));
        doNothing().when(productRepository).deleteById("507f1f77bcf86cd799439011");
        doNothing().when(kafkaProducerService).publishProductDeleteEvent(anyString(), anyString());

        // Act
        productService.deleteProduct("507f1f77bcf86cd799439011");

        // Assert
        verify(productRepository, times(1)).deleteById("507f1f77bcf86cd799439011");
        verify(kafkaProducerService, times(1))
                .publishProductDeleteEvent(eq("507f1f77bcf86cd799439011"), eq("Laptop"));
    }

    @Test
    void testDeleteProduct_NotFound() {
        // Arrange
        when(productRepository.findById(anyString()))
                .thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(ProductNotFoundException.class, () ->
                productService.deleteProduct("invalid-id")
        );
    }

    @Test
    void testGetActiveProducts() {
        // Arrange
        List<Product> activeProducts = Arrays.asList(product);
        when(productRepository.findByActiveTrue()).thenReturn(activeProducts);

        // Act
        List<ProductDTO> result = productService.getActiveProducts();

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertTrue(result.get(0).getActive());
    }

    @Test
    void testGetProductsByCategory() {
        // Arrange
        List<Product> products = Arrays.asList(product);
        when(productRepository.findByCategory("Electronics")).thenReturn(products);

        // Act
        List<ProductDTO> result = productService.getProductsByCategory("Electronics");

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Electronics", result.get(0).getCategory());
    }
}
