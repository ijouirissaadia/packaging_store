package com.example.demo.Services;

/*
 * ==========================================================
 * SMS SERVICE
 * ==========================================================
 *
 * This interface defines what an SMS service must be able
 * to do.
 *
 * It does NOT explain HOW the SMS is sent.
 *
 * It only says:
 *
 * "If something is an SmsService, it must be able
 * to send an SMS."
 *
 */
public interface SmsService {

    /*
     * Send an SMS message to a phone number.
     *
     * @param phoneNumber the destination phone number
     * @param message     the message we want to send
     */
    void sendSms(
            String phoneNumber,
            String message
    );

}