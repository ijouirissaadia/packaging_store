package com.example.demo.Models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;


import java.util.HashSet;
import java.util.Set;

@Entity
//just test
@Table(name = "users")

public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
        @Column(nullable = false)

    private String fullName;
    //for not using email multiple times, it's should be unique
    @Column(nullable = false, unique = true)
private String email;   
    @Column(nullable = false)
 private String password;



 /*
     * =====================================
     * MANY TO MANY RELATIONSHIP
     * =====================================
     *
     * One user
     * can have many roles.
     *
     * One role
     * can belong to many users.
     *
     */
    @ManyToMany(fetch = FetchType.EAGER)

    /*
     * Join table created in MySQL.
     */
    @JoinTable(

            name = "user_roles",

            joinColumns = @JoinColumn(name = "user_id"),

            inverseJoinColumns =
            @JoinColumn(name = "role_id")

    )
    private Set<Role> roles = new HashSet<>();


    public User() {
    }

    /*
     * Constructor with parameters.
     */
      public User(Long id,
                String fullName,
                String email,
                String password,
                Set<Role> roles) {

        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.password = password;
        this.roles = roles;
    }

    // ===== GETTERS =====

    public Long getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

        public Set<Role> getRoles() {
        return roles;
    }


    // ===== SETTERS =====

    public void setId(Long id) {
        this.id = id;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setRoles(Set<Role> roles) {
        this.roles = roles;
    }

}
