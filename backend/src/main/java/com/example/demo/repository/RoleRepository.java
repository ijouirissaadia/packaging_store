package com.example.demo.repository;

import com.example.demo.Models.Role;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/*
 * Repository responsible for communicating
 * with the database for Role operations.
 */
public interface RoleRepository
        extends JpaRepository<Role, Long> {

    /*
     * Find role by its name.
     *
     * Example:
     *
     * ADMIN
     * CUSTOMER
     */
    Optional<Role> findByName(String name);

}
