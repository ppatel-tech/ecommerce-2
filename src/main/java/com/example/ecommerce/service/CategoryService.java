package com.example.ecommerce.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.ecommerce.dto.createCategoryRequest;
import com.example.ecommerce.entity.Category;
import com.example.ecommerce.repository.CategoryRepository;

/**
 * The @Service annotation marks this as a Service component.
 * Service layer is where the "Business Logic" of your application lives.
 * It sits between the Controller (which handles web requests) and the
 * Repository (which handles database access).
 */
@Service
public class CategoryService {

    /**
     * Define the repository we need to interact with the database.
     * We mark it 'final' to ensure it's initialized correctly via the constructor.
     */
    private final CategoryRepository categoryRepository;

    /**
     * Constructor Injection: This is the recommended way to inject dependencies in
     * Spring.
     * Spring automatically provides an instance of CategoryRepository when
     * CategoryService is created.
     */
    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    /**
     * Business Logic: Creates a new category.
     * Here we can add extra logic like trimming whitespace or checking
     * if the name already exists.
     */
    public Category createCategory(createCategoryRequest request) {
        Category category = new Category();
        category.setName(request.getName().trim());
        // We delegate the actual saving to the repository layer.
        return categoryRepository.save(category);
    }

    /**
     * Returns a list of all categories stored in the database.
     */
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    /**
     * Deletes a category by its unique ID.
     */
    public void deleteByid(Long id) {

        categoryRepository.deleteById(id);
    }

}
