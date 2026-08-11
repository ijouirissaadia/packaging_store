package com.example.demo.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/*
 * ==========================================================
 * LOGIN REQUEST
 * ==========================================================
 *
 * This DTO represents the JSON that the user sends
 * when trying to log in.
 *
 * Example:
 *
 * {
 *     "email": "nour@gmail.com",
 *     "password": "123456"
 * }
 *
 */
public class LoginRequest {

    /*
     * User's email.
     */
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;


    /*
     * User's password.
     */
    @NotBlank(message = "Password is required")
    private String password;


    /*
     * Empty constructor.
     *
     * Jackson uses it to create the Java object
     * from the JSON request.
     */
    public LoginRequest() {
    }


    public String getEmail() {
        return email;
    }


    public void setEmail(String email) {
        this.email = email;
    }


    public String getPassword() {
        return password;
    }


    public void setPassword(String password) {
        this.password = password;
    }
}