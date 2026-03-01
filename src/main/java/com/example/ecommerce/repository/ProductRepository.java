package com.example.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ecommerce.entity.Product;

/**
 * The Repository layer sits between the Service layer and the Database.
 * It is responsible for translating Java object operations into SQL queries.
 * 
 * Extending JpaRepository gives us powerful features like:
 * - Pagination and Sorting.
 * - Single-line data access methods.
 * - Automatic connection management and transaction handling.
 */
public interface ProductRepository extends JpaRepository<Product, Long> {
    /**
     * Spring Data JPA creates the implementation of this interface dynamically
     * when the application starts. You don't need to write a
     * 'ProductRepositoryImpl' class.
     */
}
