package com.example.ecommerce.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotNull;

/**
 * This DTO is used when a client wants to update an existing product.
 * Notice that fields are not marked with @NotBlank or @NotNull (except
 * categoryId),
 * which could allow for partial updates (Patch-like behavior) where only
 * provided
 * fields are updated.
 */
public class UpdateProductRequest {

    private String name;

    private String description;

    private BigDecimal price;

    private Integer stockQuantity;

    /**
     * Even if we don't update name or price, we often need the categoryId
     * to ensure the product remains linked to a valid category.
     */
    @NotNull
    private Long categoryId;

    public UpdateProductRequest() {
    }

    /**
     * Standard Getters and Setters.
     */
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Integer getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(Integer stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

}
