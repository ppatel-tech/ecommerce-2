package com.example.ecommerce.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.example.ecommerce.dto.CreateProductRequest;
import com.example.ecommerce.dto.ProductResponse;
import com.example.ecommerce.dto.UpdateProductRequest;
import com.example.ecommerce.entity.Category;
import com.example.ecommerce.entity.Product;
import com.example.ecommerce.exception.ResourceNotFoundException;
import com.example.ecommerce.repository.CategoryRepository;
import com.example.ecommerce.repository.ProductRepository;

/**
 * The @Service layer is responsible for orchestrating the data flow.
 * It handles transactions, complex calculations, and coordinates between
 * multiple repositories if needed.
 */
@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    /**
     * Constructor Injection allows for easier unit testing because you
     * can pass "mock" repositories into the service.
     */
    public ProductService(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    /**
     * Fetches all products. In a real-world app, you might apply sorting
     * or filtering here.
     */
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    /**
     * Retrieves a single product or throws a custom 404 error if not found.
     * .orElseThrow() is a clean way to handle missing data using Java Optionals.
     */
    public ProductResponse getProductById(Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("product not found with id " + id));

        return mapToProductResponse(product);
    }

    /**
     * Workflow:
     * 1. Check if the provided Category ID actually exists.
     * 2. Map the DTO data to a new Product entity.
     * 3. Set the relationship (Link product to category).
     * 4. Save to database and return a Response DTO.
     */
    public ProductResponse createProduct(CreateProductRequest request) {

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "category is not found with id: " + request.getCategoryId()));

        Product product = new Product();

        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());

        product.setCategory(category);

        product.setStockQuantity(request.getStockQuantity());
        // We set audit timestamps manually here, though JPA can automate this with
        // @CreatedDate.
        product.setCreatedAt(LocalDateTime.now());
        product.setUpdatedAt(LocalDateTime.now());

        return mapToProductResponse(productRepository.save(product));

    }

    /**
     * Workflow for Updating:
     * 1. Retrieve the existing data.
     * 2. Overwrite with new data from the DTO.
     * 3. save() is smart: it knows the product already exists (by ID) so it
     * performs an UPDATE instead of an INSERT.
     */
    public ProductResponse updateProduct(Long id, UpdateProductRequest request) {

        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "product not found with id: " + id));

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(
                        () -> new ResourceNotFoundException("category not found with id: " + request.getCategoryId()));

        existingProduct.setName(request.getName());
        existingProduct.setDescription(request.getDescription());
        existingProduct.setPrice(request.getPrice());

        existingProduct.setCategory(category);

        existingProduct.setStockQuantity(request.getStockQuantity());
        existingProduct.setUpdatedAt(LocalDateTime.now());

        return mapToProductResponse(productRepository.save(existingProduct));

    }

    /**
     * Deletes a record. It first checks for existence to throw a clear error
     * if the client tries to delete something that doesn't exist.
     */
    public void deleteProduct(Long id) {

        Product existingProduct = productRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("resource not found with id : " + id));

        productRepository.delete(existingProduct);

    }

    // manual object creation
    /*
     * public Page<Product> getProductsManually(int page, int size) {
     * // Ye raha manual object creation
     * Pageable pageable = PageRequest.of(page, size);
     * 
     * return productRepository.findAll(pageable);
     * }
     */

    public Page<ProductResponse> getProducts(Pageable pageable) {
        return productRepository.findAll(pageable)
                .map(this::mapToProductResponse);
    }

    /**
     * Mapping Logic:
     * This private method transforms an internal database Entity into an
     * external-facing Response DTO.
     */
    private ProductResponse mapToProductResponse(Product product) {

        ProductResponse response = new ProductResponse();
        response.setId(product.getId());
        response.setName(product.getName());
        response.setDescription(product.getDescription());
        response.setPrice(product.getPrice());
        response.setStockQuantity(product.getStockQuantity());
        // We extract just the ID or name from the related Category entity.
        response.setCategoryName(product.getCategory().getName());

        return response;
    }

}
