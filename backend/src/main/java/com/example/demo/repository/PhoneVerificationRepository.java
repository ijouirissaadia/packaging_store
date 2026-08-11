package com.example.demo.repository;


import com.example.demo.Models.PhoneVerification;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/*
 * ==========================================================
 * PHONE VERIFICATION REPOSITORY
 * ==========================================================
 *
 * Responsible for communicating with the
 * phone_verifications table.
 *
 */
public interface PhoneVerificationRepository
        extends JpaRepository<PhoneVerification, Long> {

    /*
     * Find a verification record using
     * the phone number and verification code.
     *
     * Example:
     *
     * phone = +212612345678
     * code  = 483921
     *
     */
    Optional<PhoneVerification> findByPhoneNumberAndVerificationCode(
            String phoneNumber,
            String verificationCode
    );

    /*
     * Find the most recent verification record
     * for a phone number.
     *
     * We will use this later when generating
     * a new verification code.
     */
    Optional<PhoneVerification>
    findTopByPhoneNumberOrderByCreatedAtDesc(
            String phoneNumber
    );

}