package com.example.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ecommerce.entity.Category;

/**
 * In Spring Boot, a Repository is an interface that acts as an abstraction over
 * the database.
 * By extending JpaRepository, Spring automatically generates all the standard
 * CRUD
 * (Create, Read, Update, Delete) methods for us at runtime.
 * 
 * JpaRepository<Category, Long> needs two parameters:
 * 1. The Entity type this repository manages (Category).
 * 2. The type of the Entity's Primary Key (Long).
 */
public interface CategoryRepository extends JpaRepository<Category, Long> {
    /**
     * Because we extend JpaRepository, we don't need to write any SQL!
     * We get methods like:
     * - save(Category entity)
     * - findAll()
     * - findById(Long id)
     * - deleteById(Long id)
     */
}
