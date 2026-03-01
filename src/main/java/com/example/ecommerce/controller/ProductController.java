package com.example.ecommerce.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

// import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.ecommerce.dto.CreateProductRequest;
import com.example.ecommerce.dto.ProductResponse;
import com.example.ecommerce.dto.UpdateProductRequest;
// import com.example.ecommerce.entity.Product;
import com.example.ecommerce.service.ProductService;

import jakarta.validation.Valid;

/**
 * ProductController defines the "API Surface" for our product resource.
 * It manages endpoints for listed products, creating, updating, and deleting
 * them.
 */
@RestController
@RequestMapping("/api/products")
public class ProductController {

    // we need Service layer so we will ask it from spring
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    /**
     * Advanced Retrieval: Supporting Pagination and Sorting.
     * By using 'Pageable', we allow clients to send query params like:
     * ?page=0&size=5&sort=price,desc
     * This prevents our API from becoming slow as our database grows.
     */
    @GetMapping
    public Page<ProductResponse> getProducts(Pageable pageable) {

        return productService.getProducts(pageable);

    }

    // create a product

    // @PostMapping handles HTTP POST requests (e.g., creating data).
    // @ResponseStatus(HttpStatus.CREATED) sends a 201 Created status code on
    // success.
    // @Valid triggers validation rules defined in the CreateProductRequest DTO.
    // @RequestBody tells Spring to map the incoming JSON body to the request
    // object.
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse createProduct(@Valid @RequestBody CreateProductRequest request) {
        return productService.createProduct(request);
    }

    /**
     * Retrieving a specific product by ID.
     * The {id} in @GetMapping is a placeholder matched to @PathVariable.
     */
    @GetMapping("/{id}")
    public ProductResponse getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    /**
     * Updating a resource.
     * We use @PutMapping because we are conceptually 'putting' a new
     * version of the resource at this location.
     */
    @PutMapping("/{id}")
    public ProductResponse updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody UpdateProductRequest request) {

        return productService.updateProduct(id, request);
    }

    /**
     * Deletion Endpoint.
     * Sending a 204 No Content response is standard practice for successful
     * deletion.
     */
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
    }

}
