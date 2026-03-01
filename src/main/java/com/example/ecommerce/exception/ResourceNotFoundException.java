package com.example.ecommerce.exception;

/**
 * Custom exceptions allow us to represent specific business-logic errors.
 * By extending RuntimeException, we can throw this exception from anywhere
 * in the code (Services, Controllers) without needing to add 'throws' to
 * every method signature.
 */
public class ResourceNotFoundException extends RuntimeException {

    /**
     * The message passed here is eventually captured by the
     * GlobalExceptionHandler and sent back in the ApiError response.
     */
    public ResourceNotFoundException(String message) {

        super(message);

    }
}
