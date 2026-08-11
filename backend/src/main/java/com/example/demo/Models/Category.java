package com.example.demo.Models;

import jakarta.persistence.*;


/*
 * ==========================================================
 * CATEGORY ENTITY
 * ==========================================================
 *
 * This class represents the "categories" table
 * in our MySQL database.
 *
 * Example:
 *
 * id | name          | description
 * ----------------------------------------------
 * 1  | Kraft Bags    | Kraft bags for packaging
 * 2  | Boxes         | Different packaging boxes
 *
 */
@Entity
@Table(name = "categories")
public class Category {


    /*
     * ======================================================
     * PRIMARY KEY
     * ======================================================
     *
     * MySQL will automatically generate this ID.
     *
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    /*
     * ======================================================
     * CATEGORY NAME
     * ======================================================
     *
     * Example:
     *
     * "Kraft Bags"
     * "Boxes"
     * "Sachets"
     *
     * nullable = false
     * means the name cannot be NULL.
     *
     * unique = true
     * means two categories cannot have the same name.
     *
     */
    @Column(nullable = false, unique = true)
    private String name;


    /*
     * ======================================================
     * CATEGORY DESCRIPTION
     * ======================================================
     *
     * Contains additional information about the category.
     *
     * Example:
     *
     * "Kraft paper bags for ecommerce packaging."
     *
     */
    @Column(columnDefinition = "TEXT")
    private String description;


    /*
     * ======================================================
     * EMPTY CONSTRUCTOR
     * ======================================================
     *
     * JPA requires a no-argument constructor.
     *
     */
    public Category() {
    }


    /*
     * ======================================================
     * CONSTRUCTOR
     * ======================================================
     *
     * Useful when we want to create a Category manually.
     *
     */
    public Category(String name, String description) {
        this.name = name;
        this.description = description;
    }


    /*
     * ======================================================
     * GETTERS
     * ======================================================
     */

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }


    /*
     * ======================================================
     * SETTERS
     * ======================================================
     */

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}