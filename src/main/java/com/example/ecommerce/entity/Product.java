package com.example.ecommerce.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/**
 * The @Entity annotation identifies this class as a database-mapped object.
 * In a Spring Boot application, entities represent the 'Model' in MVC,
 * holding the data structure that will be stored in your database.
 */
@Entity
/**
 * Maps this class to the 'products' table. Using a specific name like
 * 'products'
 * is better practice than letting JPA default to the class name.
 */
@Table(name = "products")
public class Product {

    /**
     * @Id: Marks the primary key.
     * @GeneratedValue: Instructs the database to handle ID generation using
     *                  the auto-increment feature (IDENTITY strategy).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * @Column(nullable = false): Ensures that every product must have a name.
     *                  This constraint is enforced at the database level.
     */
    @Column(nullable = false)
    private String name;

    /**
     * length = 1000: Increases the default 255 character limit to allow
     * for longer product descriptions.
     */
    @Column(length = 1000)
    private String description;

    /**
     * BigDecimal is preferred for currency/prices over double or float
     * because it avoids rounding errors inherent in floating-point math.
     */
    @Column(nullable = false)
    private BigDecimal price;

    @Column(nullable = false)
    private Integer stockQuantity;

    /**
     * Audit fields like createdAt and updatedAt help track the lifecycle of the
     * data.
     */
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    /**
     * @ManyToOne: Defines the relationship between Product and Category.
     *             'Many products' can belong to 'one category'.
     *             fetch = FetchType.LAZY: Performance optimization. The Category
     *             object
     *             is only loaded from the database when category.getName() is
     *             actually called.
     * @JoinColumn: Specifies 'category_id' as the foreign key column in this table.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    /**
     * Mandatory no-args constructor for JPA internal use (reflection).
     */
    public Product() {

    }

    /**
     * Standard Getters and Setters.
     * In modern Spring Boot, these can often be replaced by @Data from Lombok,
     * but writing them out shows the explicit data flow.
     */
    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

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

}
