package com.example.ecommerce.exception;

import java.util.HashMap;
import java.util.Map;
import org.springframework.validation.FieldError;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

/**
 * @ControllerAdvice is a specialization of @Component that allows handling
 *                   exceptions across the whole application in one central
 *                   place.
 * 
 *                   Think of it as a "Global Interceptor." Whenever any
 *                   Controller throws an
 *                   exception, this class intercepts it before it reaches the
 *                   client.
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    /**
     * @ExceptionHandler tells Spring to route a specific exception type to this
     *                   method.
     * 
     *                   MethodArgumentNotValidException is thrown when:
     *                   1. A Controller method uses @Valid on a request body.
     *                   2. The incoming JSON fails the validation rules
     *                   (like @NotBlank or @Min)
     *                   defined in the DTO.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleValidationExceptions(MethodArgumentNotValidException ex) {

        /**
         * We extract the specific field errors (e.g., "price: must be greater than 0")
         * and put them into a Map to send a clear response to the frontend.
         */
        Map<String, String> fieldErrors = new HashMap<>();

        for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            fieldErrors.put(error.getField(), error.getDefaultMessage());
        }

        // We wrap the errors in our custom ApiError object with a 400 Bad Request
        // status.
        ApiError apiError = new ApiError(HttpStatus.BAD_REQUEST.value(), "validation Failed", fieldErrors);

        return new ResponseEntity<>(apiError, HttpStatus.BAD_REQUEST);
    }

    /**
     * Handles our custom ResourceNotFoundException.
     * Returns a 404 Not Found status with the specific error message.
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiError> handleResourceNotFound(ResourceNotFoundException ex) {

        ApiError apiError = new ApiError(
                HttpStatus.NOT_FOUND.value(), ex.getMessage(), null);

        return new ResponseEntity<>(apiError, HttpStatus.NOT_FOUND);
    }

    /**
     * DataIntegrityViolationException is thrown when a database constraint is
     * violated
     * (e.g., trying to save a category name that already exists when it's marked as
     * UNIQUE).
     */
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiError> handleDataIntegrityViolation(DataIntegrityViolationException ex) {

        ApiError apiError = new ApiError(HttpStatus.BAD_REQUEST.value(), "data integrity violation",
                Map.of("error", "Resource already exists or violates Constraints"));

        return new ResponseEntity<>(apiError, HttpStatus.BAD_REQUEST);

    }

}
