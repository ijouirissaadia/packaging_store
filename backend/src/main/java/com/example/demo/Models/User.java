package com.example.demo.Models;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import org.springframework.security.core.userdetails.UserDetails;

/*
 * ==================================================
 * USER ENTITY
 * ==================================================
 *
 * Represents one user of the application.
 *
 * Every user has:
 * - Personal information
 * - Login information
 * - Security status
 * - One or more roles
 *
 */

// UserDetailsservice Give me the security information for the user

@Entity
@Table(name = "users")
public class User implements UserDetails  {

    /*
     * ===============================
     * PRIMARY KEY
     * ===============================
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /*
     * User's full name
     */
    @Column(nullable = false)
    private String fullName;

    /*
     * Email
     *
     * Must be unique.
     */
    @Column(nullable = false, unique = true)
    private String email;

    /*
     * Phone number
     *
     * Example:
     * +212612345678
     */
    @Column(nullable = false, unique = true)
    private String phoneNumber;

    /*
     * Encrypted password.
     *
     * Never store plain passwords.
     */
    @Column(nullable = false)
    private String password;

    /*
     * Account enabled?
     *
     * false = user cannot login
     * true = login allowed
     */
    @Column(nullable = false)
    private Boolean enabled = false;

    /*
     * Phone verified?
     *
     * false = waiting for SMS verification
     * true = verified
     */
    @Column(nullable = false)
    private Boolean phoneVerified = false;

    /*
     * Date of creation.
     */
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    /*
     * Last update date.
     */
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    /*
     * User roles.
     */
    @ManyToMany(fetch = FetchType.EAGER)

    @JoinTable(
            name = "user_roles",

            joinColumns =
            @JoinColumn(name = "user_id"),

            inverseJoinColumns =
            @JoinColumn(name = "role_id")
    )
    private Set<Role> roles = new HashSet<>();

    /*
     * ===================================
     * Automatically executed before INSERT
     * ===================================
     */
    @PrePersist
    public void onCreate() {

        createdAt = LocalDateTime.now();

        updatedAt = LocalDateTime.now();

    }

    /*
     * ===================================
     * Automatically executed before UPDATE
     * ===================================
     */
    @PreUpdate
    public void onUpdate() {

        updatedAt = LocalDateTime.now();

    }

    /*
     * Empty constructor
     */
    public User() {
    }

    /*
     * ===============================
     * GETTERS
     * ===============================
     */

    public Long getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getPassword() {
        return password;
    }

    // @Override
    // public java.util.Collection<? extends org.springframework.security.core.GrantedAuthority> getAuthorities() {
    //     return roles.stream()
    //             .map(role -> new org.springframework.security.core.authority.SimpleGrantedAuthority(role.getName()))
    //             .collect(java.util.stream.Collectors.toSet());
    // }

    @Override
public java.util.Collection<? extends org.springframework.security.core.GrantedAuthority> getAuthorities() {

    /*
     * Convert our application's roles into
     * Spring Security authorities.
     *
     * Database:
     *
     *     ADMIN
     *     CUSTOMER
     *
     * Spring Security receives:
     *
     *     ROLE_ADMIN
     *     ROLE_CUSTOMER
     *
     * The "ROLE_" prefix is used by Spring Security
     * when we use hasRole().
     */
    
    return roles.stream()
            .map(role ->
                    new org.springframework.security.core.authority.SimpleGrantedAuthority(
                            "ROLE_" + role.getName()
                    )
            )
            .collect(java.util.stream.Collectors.toSet());
}
   


@Override
    public String getUsername() {
        return email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return enabled != null && enabled;
    }

    public Boolean getEnabled() {
        return enabled;
    }

    public Boolean getPhoneVerified() {
        return phoneVerified;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public Set<Role> getRoles() {
        return roles;
    }


    public void setId(Long id) {
        this.id = id;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    public void setPhoneVerified(Boolean phoneVerified) {
        this.phoneVerified = phoneVerified;
    }

    public void setRoles(Set<Role> roles) {
        this.roles = roles;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

}