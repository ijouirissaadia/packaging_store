package com.example.demo.Models;

import jakarta.persistence.*;

import java.time.LocalDateTime;

/*
 * ==========================================================
 * PHONE VERIFICATION ENTITY
 * ==========================================================
 *
 * This entity represents an SMS verification code.
 *
 * Example:
 *
 * phoneNumber       = +212612345678
 * verificationCode = 483921
 * expiresAt         = 2026-08-07 10:15
 * verified          = false
 *
 * The information will be stored in:
 *
 * phone_verifications
 *
 */
@Entity
@Table(name = "phone_verifications")
public class PhoneVerification {

    /*
     * ==========================================
     * PRIMARY KEY
     * ==========================================
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /*
     * Phone number that should be verified.
     *
     * We store the phone number here so that
     * we know which phone the code belongs to.
     */
    @Column(nullable = false)
    private String phoneNumber;

    /*
     * Six-digit verification code.
     *
     * Example:
     *
     * 483921
     */
    @Column(nullable = false)
    private String verificationCode;

    /*
     * Date/time when the code expires.
     *
     * Example:
     *
     * Code generated at 10:10
     * Code expires at 10:15
     */
    @Column(nullable = false)
    private LocalDateTime expiresAt;

    /*
     * Indicates whether this code has already
     * been successfully used.
     *
     * false = not verified yet
     * true  = already used
     */
    @Column(nullable = false)
    private Boolean verified = false;

    /*
     * Date/time when the verification record
     * was created.
     */
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    /*
     * Automatically executed before inserting
     * a new verification record.
     */
    @PrePersist
    public void onCreate() {

        createdAt = LocalDateTime.now();

    }

    /*
     * Empty constructor required by JPA.
     */
    public PhoneVerification() {
    }

    /*
     * ==========================================
     * GETTERS
     * ==========================================
     */

    public Long getId() {
        return id;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getVerificationCode() {
        return verificationCode;
    }

    public LocalDateTime getExpiresAt() {
        return expiresAt;
    }

    public Boolean getVerified() {
        return verified;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    /*
     * ==========================================
     * SETTERS
     * ==========================================
     */

    public void setId(Long id) {
        this.id = id;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setVerificationCode(String verificationCode) {
        this.verificationCode = verificationCode;
    }

    public void setExpiresAt(LocalDateTime expiresAt) {
        this.expiresAt = expiresAt;
    }

    public void setVerified(Boolean verified) {
        this.verified = verified;
    }

}