package com.example.demo.exception;

/*
 * ============================================
 * Custom Exception
 * ============================================
 *
 * This exception is thrown whenever
 * a requested resource doesn't exist.
 *
 * Example:
 *
 * User not found
 * Product not found
 * Category not found
 *
 */

public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }

}