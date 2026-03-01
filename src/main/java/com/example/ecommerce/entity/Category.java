package com.example.ecommerce.entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

/**
 * The @Entity annotation identifies this class as a JPA entity.
 * It maps this class to a database table, allowing Spring Data JPA to handle
 * persistence logic
 * (saving, updating, deleting) automatically without writing manual SQL
 * queries.
 */
@Entity
/**
 * The @Table annotation specifies the actual name of the table in the database.
 * If omitted, JPA would use the class name "Category" as the table name.
 */
@Table(name = "categories")
public class Category {

    /**
     * @Id marks this field as the Primary Key, which uniquely identifies each
     *     record in the table.
     * @GeneratedValue(strategy = GenerationType.IDENTITY) specifies that the
     *                          database
     *                          should automatically assign an auto-incrementing ID
     *                          when a new category is saved.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * @Column allows us to define database constraints.
     *         nullable = false: Ensures the name cannot be empty (NOT NULL).
     *         unique = true: Ensures no two categories can have the same name.
     */
    @Column(nullable = false, unique = true)
    private String name;

    @OneToMany(mappedBy = "category")
    private List<Product> products;

    /**
     * Default constructor (no-args) is REQUIRED by Hibernate/JPA.
     * When Hibernate fetches data from the database, it uses this constructor to
     * create
     * an object instance before filling it with data using reflection.
     */
    public Category() {
    }

    /**
     * Getters and seters follow the JavaBean naming convention.
     * They provide controlled access to private fields, which is the principle of
     * Encapsulation.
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

}
