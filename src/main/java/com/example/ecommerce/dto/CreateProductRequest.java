package com.example.ecommerce.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * DTO (Data Transfer Object) pattern is used to define the structure of data
 * entering or leaving our API.
 * 
 * Why use DTOs instead of Entities?
 * 1. Security: Don't expose internal database fields (like passwords or
 * internal IDs).
 * 2. Versioning: You can change the database without breaking the API for
 * clients.
 * 3. Validation: DTOs allow us to validate incoming data before it even hits
 * our services.
 */
public class CreateProductRequest {

    /**
     * @NotBlank: Part of Bean Validation API. Ensures the name is not null
     *            and not just empty whitespace. If a user sends an empty string,
     *            Spring will return a 400 Bad Request automatically.
     */
    @NotBlank
    private String name;

    /**
     * @Size: Restricts the length of the string. This prevents users from
     *        sending massive blocks of text that might crash the database or app.
     */
    @Size(max = 1000)
    private String description;

    /**
     * @NotNull: Ensures the field must be present.
     * @DecimalMin: Ensures the price is a positive number.
     *              inclusive = false means the price MUST be greater than 0.0, not
     *              equal to it.
     */
    @NotNull
    @DecimalMin(value = "0.0", inclusive = false)
    private BigDecimal price;

    /**
     * @Min(0): Ensures we don't accidentally set a negative stock level.
     */
    @NotNull
    @Min(0)
    private Integer stockQuantity;

    /**
     * Instead of passing a whole Category object, the client just sends the ID.
     * This simplifies the JSON request from the frontend.
     */
    private Long categoryId;

    public CreateProductRequest() {
    }

    /**
     * Standard Getters and Setters.
     * These are used by Jackson (Java JSON library) to map JSON fields
     * to these Java fields.
     */
    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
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

}
