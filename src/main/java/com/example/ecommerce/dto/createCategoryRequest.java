package com.example.ecommerce.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * This DTO handles the creation of a new category.
 * It's a simple wrapper for the 'name' field, isolating it from the Category
 * entity.
 */
public class createCategoryRequest {

    /**
     * @NotBlank ensures the category name is provided and isn't just whitespace.
     */
    @NotBlank
    private String name;

    /**
     * Default constructor for JSON deserialization by libraries like Jackson.
     */
    public createCategoryRequest() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

}
