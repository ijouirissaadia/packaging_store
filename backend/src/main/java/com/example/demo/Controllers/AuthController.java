
package com.example.demo.Controllers;

import com.example.demo.dto.auth.*;
import com.example.demo.dto.request.VerifyPhoneRequest;
import com.example.demo.Services.AuthService;
import com.example.demo.dto.auth.LoginRequest;
import com.example.demo.dto.auth.AuthResponse;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(
            AuthService authService) {
        this.authService = authService;
    }

    /*
     * Register API
     */
    // @PostMapping("/register")
    // public String register( @Valid @RequestBody RegisterRequest request) {

    //     authService.register(request);

    //     return "User registered successfully";
    // }



    @PostMapping("/register")
public String register(@Valid @RequestBody RegisterRequest request) {

    System.out.println("===== REGISTER ENDPOINT CALLED =====");

    authService.register(request);

    return "User registered successfully";
}

    /*
     * Login API
     */
    // @PostMapping("/login")
    // public AuthResponse login( @Valid @RequestBody LoginRequest request) {

    //     return authService.login(request);
    // }


    @PostMapping("/verify-phone")
public ResponseEntity<String> verifyPhone(
        @Valid @RequestBody VerifyPhoneRequest request
) {

    /*
     * Send the phone number and OTP to AuthService.
     */
    authService.verifyPhone(
            request.getPhoneNumber(),
            request.getCode()
    );


    /*
     * If we reach this point, verification was
     * successful.
     */
    return ResponseEntity.ok(
            "Phone verified successfully"
    );
}


@PostMapping("/login")
public ResponseEntity<AuthResponse> login(
        @Valid @RequestBody LoginRequest request
) {

    /*
     * Ask AuthService to authenticate the user.
     */
    AuthResponse response =
            authService.login(request);


    /*
     * Return the JWT token to the client.
     */
    return ResponseEntity.ok(response);
}
}
