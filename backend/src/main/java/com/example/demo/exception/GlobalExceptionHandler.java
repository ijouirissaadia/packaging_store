package com.example.demo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/*
 * ============================================
 * Global Exception Handler
 * ============================================
 *
 * This class catches exceptions thrown
 * anywhere in the application.
 *
 * 
 * 
 * @RestControllerAdvice doesn't receive requests.

Instead, it watches all your controllers and handles things like:

Exceptions (errors)
Validation errors
Global responses
 */

@RestControllerAdvice
public class GlobalExceptionHandler {

    /*
     * Handles ResourceNotFoundException
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleResourceNotFound(
            ResourceNotFoundException ex
    ) {

        Map<String, Object> error = new HashMap<>();

        error.put("timestamp", LocalDateTime.now());

        error.put("status", HttpStatus.NOT_FOUND.value());

        error.put("error", ex.getMessage());

        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);

    }


    /*
 * Handles IllegalStateException.
 *
 * Example:
 *
 * - Verification code expired
 * - Verification code already used
 */
@ExceptionHandler(IllegalStateException.class)
public ResponseEntity<Map<String, Object>> handleIllegalState(
        IllegalStateException ex
) {

    Map<String, Object> error = new HashMap<>();

    error.put(
            "timestamp",
            LocalDateTime.now()
    );

    error.put(
            "status",
            HttpStatus.BAD_REQUEST.value()
    );

    error.put(
            "error",
            ex.getMessage()
    );

    return new ResponseEntity<>(
            error,
            HttpStatus.BAD_REQUEST
    );
}

}