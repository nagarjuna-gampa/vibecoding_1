package com.ecommerce.product.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * Product Price DTO - Data Transfer Object for Product Price
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductPriceDTO {

    private String id;

    private String productName;

    private BigDecimal price;

    private Integer stockQuantity;

    private String sku;
}
