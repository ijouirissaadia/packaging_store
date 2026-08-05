package com.example.demo.Models;

import jakarta.persistence.*;

/*
 * ==========================================
 * ROLE ENTITY
 * ==========================================
 *
 * This class represents the "roles" table.
 *
 * Example:
 *
 * id | name
 * ---------------
 * 1  | ADMIN
 * 2  | CUSTOMER
 *
 */

@Entity
@Table(name = "roles")


public class Role {

    /*
     * Primary Key
     *
     * MySQL generates the ID automatically.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /*
     * Role name
     *
     * Example:
     * ADMIN
     * CUSTOMER
     */
    @Column(nullable = false, unique = true)
    private String name;

    /*
     * Empty constructor
     *
     * Required by JPA.
     */
    public Role() {
    }

    /*
     * Constructor with parameters.
     */
    public Role(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    /*
     * ===== GETTERS =====
     */

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    /*
     * ===== SETTERS =====
     */

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

}
