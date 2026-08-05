package com.example.demo.dto.auth;


/*
 * Returned after successful login.
 */
public class AuthResponse {

    private String token;

    public AuthResponse(String token) {
        this.token = token;
    }

    public String getToken() {
        return token;
    }
}
