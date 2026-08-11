package com.example.demo.Services;


import org.springframework.stereotype.Service;

/*
 * ==========================================================
 * CONSOLE SMS SERVICE
 * ==========================================================
 *
 * This is a temporary implementation of SmsService.
 *
 * Instead of actually sending an SMS, it prints the message
 * in the Spring Boot console.
 *
 * We are doing this because we are still developing/testing
 * the application.
 *
 */
@Service
public class ConsoleSmsService implements SmsService {

    /*
     * Implementation of the sendSms() method defined
     * by the SmsService interface.
     */
    @Override
    public void sendSms(
            String phoneNumber,
            String message
    ) {

        System.out.println();
        System.out.println("========================================");
        System.out.println("              SMS MESSAGE");
        System.out.println("========================================");
        System.out.println("To: " + phoneNumber);
        System.out.println("Message: " + message);
        System.out.println("========================================");
        System.out.println();

    }

}