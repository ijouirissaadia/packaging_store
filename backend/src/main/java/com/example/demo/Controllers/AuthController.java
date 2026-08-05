
package com.example.demo.Controllers;

import com.example.demo.dto.auth.*;
import com.example.demo.Services.AuthService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(
            AuthService authService
    ) {
        this.authService = authService;
    }

    /*
     * Register API
     */
    @PostMapping("/register")
    public String register(
            @Valid
            @RequestBody RegisterRequest request
    ) {

        authService.register(request);

        return "User registered successfully";
    }

    /*
     * Login API
     */
    @PostMapping("/login")
    public AuthResponse login(
            @Valid
            @RequestBody LoginRequest request
    ) {

        return authService.login(request);
    }
}
