package com.example.ecommerce.exception;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * ApiError is a custom POJO (Plain Old Java Object) used to structure
 * the error messages sent back to the client.
 * 
 * Instead of sending a confusing stack trace, we send a clean JSON object
 * containing only the relevant information.
 */
public class ApiError {
    /**
     * The HTTP status code (e.g., 400 for Bad Request, 404 for Not Found).
     */
    private int status;

    /**
     * A human-readable summary of the error.
     */
    private String error;

    /**
     * The exact time the error occurred. This is helpful for debugging logs.
     */
    private LocalDateTime timestamp;

    /**
     * A map to hold specific field-level errors.
     * Example: "price" -> "Price must be greater than 0"
     */
    private Map<String, String> errors;

    /**
     * Constructor to initialize the error response.
     * We set the timestamp automatically to the current time.
     */
    public ApiError(int status, String error, Map<String, String> errors) {
        this.status = status;
        this.error = error;
        this.errors = errors;
        this.timestamp = LocalDateTime.now();
    }

    /**
     * Getters are required so that the Jackson library can read the fields
     * and convert them into a JSON string for the API response.
     */
    public int getStatus() {
        return status;
    }

    public String getError() {
        return error;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public Map<String, String> getErrors() {
        return errors;
    }

}
