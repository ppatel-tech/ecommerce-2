package com.example.ecommerce.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * ProductResponse is a DTO used for sending data FROM the server TO the client.
 * 
 * Why have a separate Response DTO?
 * 1. Data Transformation: We can format dates or flatten relationships.
 * 2. Performance: We only send the fields the client actually needs.
 * 3. Separation of Concerns: The database structure (Entity) can differ
 * from what the UI displays.
 */
public class ProductResponse {

    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private Integer stockQuantity;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    /**
     * Instead of returning the entire Category object (which might lead to
     * recursion
     * or unnecessary data loading), we just return the name or ID.
     */
    private String categoryName;

    public ProductResponse() {
    }

    /**
     * Getters and Setters.
     */
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

}
