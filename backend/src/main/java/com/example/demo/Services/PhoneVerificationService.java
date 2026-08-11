package com.example.demo.Services;

import com.example.demo.Models.PhoneVerification;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.PhoneVerificationRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

/*
 * ==========================================================
 * PHONE VERIFICATION SERVICE
 * ==========================================================
 *
 * This service manages SMS verification codes.
 *
 * Its responsibilities are:
 *
 * 1. Generate a 6-digit verification code.
 * 2. Save the code in the database.
 * 3. Give the code to our SMS service.
 * 4. Check a code entered by the user.
 * 5. Check whether the code has expired.
 *
 */
@Service
public class PhoneVerificationService {

    private final PhoneVerificationRepository
            phoneVerificationRepository;

            private final SmsService smsService;

    /*
     * Constructor Injection
     *
     * Spring automatically gives us an instance
     * of PhoneVerificationRepository.
     */
    public PhoneVerificationService(
        PhoneVerificationRepository phoneVerificationRepository,
        SmsService smsService
) {

    this.phoneVerificationRepository =
            phoneVerificationRepository;

    this.smsService = smsService;
}


    /*
     * ======================================================
     * GENERATE VERIFICATION CODE
     * ======================================================
     *
     * Generates a random 6-digit number.
     *
     * Example:
     *
     * 483921
     *
     */
    private String generateVerificationCode() {

        Random random = new Random();

        int code = 100000 + random.nextInt(900000);

        return String.valueOf(code);
    }


    /*
     * ======================================================
     * CREATE VERIFICATION
     * ======================================================
     *
     * This method:
     *
     * 1. Generates the OTP.
     * 2. Creates a PhoneVerification object.
     * 3. Associates it with the phone number.
     * 4. Gives it a 5-minute expiration time.
     * 5. Saves it in MySQL.
     *
     */
    public String createVerification(String phoneNumber) {

    /*
     * Generate a random 6-digit code.
     */
    String verificationCode =
            generateVerificationCode();


    /*
     * Create the verification entity.
     */
    PhoneVerification verification =
            new PhoneVerification();


    /*
     * Store the phone number.
     */
    verification.setPhoneNumber(phoneNumber);


    /*
     * Store the verification code.
     */
    verification.setVerificationCode(
            verificationCode
    );


    /*
     * The code will be valid for 5 minutes.
     */
    verification.setExpiresAt(
            LocalDateTime.now().plusMinutes(5)
    );


    /*
     * The code has not been used yet.
     */
    verification.setVerified(false);


    /*
     * Save the verification in MySQL.
     */
    phoneVerificationRepository.save(
            verification
    );


    /*
     * Create the SMS message.
     */
    String message =
            "Your Packaging Store verification code is: "
                    + verificationCode;


    /*
     * Ask SmsService to send the SMS.
     *
     * At the moment, ConsoleSmsService will print
     * it in the Spring Boot console.
     */
    smsService.sendSms(
            phoneNumber,
            message
    );


    /*
     * Return the generated code.
     *
     * IMPORTANT:
     * We will eventually remove this return value
     * because we should NEVER return the OTP to the
     * frontend in a real application.
     *
     * We keep it temporarily while we're learning/testing.
     */
    return verificationCode;
}


    /*
     * ======================================================
     * VERIFY CODE
     * ======================================================
     *
     * This method checks:
     *
     * 1. Does the phone/code combination exist?
     * 2. Has the code already been used?
     * 3. Has the code expired?
     *
     */
    public void verifyCode(
            String phoneNumber,
            String verificationCode
    ) {

        /*
         * Search for the verification record.
         */
        PhoneVerification verification =
                phoneVerificationRepository
                        .findByPhoneNumberAndVerificationCode(
                                phoneNumber,
                                verificationCode
                        )
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Invalid verification code"
                                )
                        );


        /*
         * Check whether the code has already
         * been used.
         */
        if (verification.getVerified()) {

            throw new IllegalStateException(
                    "Verification code has already been used"
            );
        }


        /*
         * Check whether the code has expired.
         *
         * Example:
         *
         * Current time: 10:20
         * Expiration:   10:15
         *
         * 10:20 is after 10:15
         *
         * Therefore the code is expired.
         */
        if (LocalDateTime.now()
                .isAfter(verification.getExpiresAt())) {

            throw new IllegalStateException(
                    "Verification code has expired"
            );
        }


        /*
         * Everything is correct.
         *
         * Mark the code as verified.
         */
        verification.setVerified(true);


        /*
         * Save the change in MySQL.
         */
        phoneVerificationRepository.save(
                verification
        );
    }

}
