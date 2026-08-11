package com.example.demo.Services;


import com.example.demo.Models.Role;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.RoleRepository;

import org.springframework.stereotype.Service;

/*
 * Service responsible for Role operations.
 */
@Service
public class RoleService {

    private final RoleRepository roleRepository;

    /*
     * Constructor Injection
     */
    public RoleService(RoleRepository roleRepository) {

        this.roleRepository = roleRepository;
    }

    /*
     * Find role by name.
     *
     * Example:
     * ADMIN
     * CUSTOMER
     */
    public Role findByName(String roleName) {

        return roleRepository
                .findByName(roleName)
                .orElseThrow(() ->
        new ResourceNotFoundException(
                "Role not found : " + roleName
        ));
    }

}