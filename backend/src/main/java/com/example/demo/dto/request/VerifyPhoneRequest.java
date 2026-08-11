package com.example.demo.dto.request;

import jakarta.validation.constraints.NotBlank;

/*
 * ==========================================================
 * VERIFY PHONE REQUEST
 * ==========================================================
 *
 * This DTO represents the JSON that the mobile application
 * will send when the user enters the SMS verification code.
 *
 * Example:
 *
 * {
 *     "phoneNumber": "+212612345678",
 *     "code": "483921"
 * }
 *
 */
public class VerifyPhoneRequest {

    /*
     * The phone number that we want to verify.
     */
    @NotBlank(message = "Phone number is required")
    private String phoneNumber;

    /*
     * The 6-digit code received by SMS.
     */
    @NotBlank(message = "Verification code is required")
    private String code;


    /*
     * Empty constructor.
     *
     * Jackson uses this constructor to create the Java
     * object from the JSON request.
     */
    public VerifyPhoneRequest() {
    }


    /*
     * Getter for phoneNumber.
     */
    public String getPhoneNumber() {
        return phoneNumber;
    }


    /*
     * Setter for phoneNumber.
     */
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }


    /*
     * Getter for code.
     */
    public String getCode() {
        return code;
    }


    /*
     * Setter for code.
     */
    public void setCode(String code) {
        this.code = code;
    }

}