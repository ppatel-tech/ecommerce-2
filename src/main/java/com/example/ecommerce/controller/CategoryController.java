package com.example.ecommerce.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.ecommerce.dto.CategoryResponse;
import com.example.ecommerce.dto.createCategoryRequest;
import com.example.ecommerce.service.CategoryService;

import jakarta.validation.Valid;

/**
 * @RestController marks this class as a RESTful Controller.
 *                 It combines @Controller and @ResponseBody, meaning every
 *                 method's
 *                 return value is automatically converted to JSON and sent to
 *                 the client.
 */
@RestController
/**
 * @RequestMapping sets the base URL path for this controller.
 *                 All endpoints in this class will start with
 *                 "/api/categories".
 */
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryService categoryService;

    /**
     * Constructor Injection ensures the Controller has its dependencies
     * before it starts handling requests.
     */
    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    /**
     * @PostMapping handles HTTP POST requests for creating new resources.
     * @ResponseStatus(HttpStatus.CREATED) sends a 201 status code (Standard for
     *                                     successful creation).
     * @Valid ensures the 'request' DTO meets all its validation rules before the
     *        method runs.
     * @RequestBody tells Spring to parse the incoming JSON JSON into the 'request'
     *              object.
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CategoryResponse createCategory(@Valid @RequestBody createCategoryRequest request) {
        // Data Flow: Request -> Controller -> Service -> Repository -> Database
        return categoryService.createCategory(request);
    }

    /**
     * @GetMapping handles HTTP GET requests for retrieving data.
     */
    @GetMapping
    public List<CategoryResponse> getAllCategories() {
        return categoryService.getAllCategories();
    }

    /**
     * @DeleteMapping handles HTTP DELETE requests.
     * @PathVariable extracts the {id} value from the URL path.
     * @ResponseStatus(HttpStatus.NO_CONTENT) sends a 204 status code (Success, but
     *                                        no body to return).
     */
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {

        categoryService.deleteByid(id);

    }

}
