package com.example.demo.Controllers;


import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


/*
 * ==========================================================
 * ROLE TEST CONTROLLER
 * ==========================================================
 *
 * This controller is only for testing our authorization.
 *
 * Later, we will remove it or replace it with real
 * product/category/admin endpoints.
 *
 */
@RestController
@RequestMapping("/api/roles")
public class RoleTestController {


    /*
     * ======================================================
     * ADMIN TEST
     * ======================================================
     *
     * Only users with ROLE_ADMIN can enter here.
     */
    @GetMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> adminTest() {

        return ResponseEntity.ok(
                "You are an ADMIN. Access granted!"
        );
    }


    /*
     * ======================================================
     * CUSTOMER TEST
     * ======================================================
     *
     * Only users with ROLE_CUSTOMER can enter here.
     */
    @GetMapping("/customer")
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<String> customerTest() {

        return ResponseEntity.ok(
                "You are a CUSTOMER. Access granted!"
        );
    }
}
