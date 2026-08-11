package com.example.demo.dto.auth;


/*
 * Returned after successful login.
 */



/*
 * ==========================================================
 * AUTH RESPONSE
 * ==========================================================
 *
 * This object represents the response that our backend
 * sends after successful login.
 *
 * Example:
 *
 * {
 *     "token": "eyJhbGciOiJIUzI1NiJ9..."
 * }
 *
 */
public class AuthResponse {

    private String token;


    public AuthResponse(String token) {
        this.token = token;
    }


    public String getToken() {
        return token;
    }


    public void setToken(String token) {
        this.token = token;
    }
}