package com.example.demo.Services;

import com.example.demo.dto.auth.*;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.Models.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.security.JwtService;
import com.example.demo.Models.Role;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;



     @Service
public class AuthService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final JwtService jwtService;

    private final RoleService roleService;

    private final PhoneVerificationService phoneVerificationService;


    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService,
            RoleService roleService,
            PhoneVerificationService phoneVerificationService
    ) {

        this.userRepository = userRepository;

        this.passwordEncoder = passwordEncoder;

        this.jwtService = jwtService;

        this.roleService = roleService;

        this.phoneVerificationService =
                phoneVerificationService;
    }

        /*
         * Register user.
         */
        // public void register(
        // RegisterRequest request) {

        // User user = new User();

        // user.setFullName(
        // request.getFullName());

        // user.setEmail(
        // request.getEmail());

        // user.setPassword(
        // passwordEncoder.encode(
        // request.getPassword()));

        // userRepository.save(user);
        // }
       public void register(RegisterRequest request) {

    /*
     * ============================================
     * 1. CHECK EMAIL
     * ============================================
     *
     * We don't want two accounts with the same email.
     */
    if (userRepository.existsByEmail(request.getEmail())) {

        throw new IllegalStateException(
                "Email is already registered"
        );
    }


    /*
     * ============================================
     * 2. CHECK PHONE NUMBER
     * ============================================
     *
     * We also don't want two accounts using
     * the same phone number.
     */
    if (userRepository.existsByPhoneNumber(
            request.getPhoneNumber()
    )) {

        throw new IllegalStateException(
                "Phone number is already registered"
        );
    }


    /*
     * ============================================
     * 3. CREATE USER
     * ============================================
     */
    User user = new User();


    /*
     * Copy the user's name from the DTO.
     */
    user.setFullName(
            request.getFullName()
    );


    /*
     * Copy the email.
     */
    user.setEmail(
            request.getEmail()
    );


    /*
     * Copy the phone number.
     */
    user.setPhoneNumber(
            request.getPhoneNumber()
    );


    /*
     * ============================================
     * 4. ENCRYPT PASSWORD
     * ============================================
     *
     * NEVER save the plain password.
     *
     * Example:
     *
     * User sends:
     * 123456
     *
     * Database receives something like:
     * $2a$10$....
     */
    user.setPassword(
            passwordEncoder.encode(
                    request.getPassword()
            )
    );


    /*
     * ============================================
     * 5. ACCOUNT IS NOT ENABLED YET
     * ============================================
     *
     * The user must verify their phone first.
     */
    user.setEnabled(false);


    /*
     * ============================================
     * 6. PHONE IS NOT VERIFIED YET
     * ============================================
     */
    user.setPhoneVerified(false);


    /*
     * ============================================
     * 7. GET CUSTOMER ROLE
     * ============================================
     *
     * We never allow the user to choose
     * ADMIN during registration.
     */
    Role customerRole =
            roleService.findByName("CUSTOMER");


    /*
     * Assign CUSTOMER role.
     */
    user.getRoles().add(customerRole);


    /*
     * ============================================
     * 8. SAVE USER
     * ============================================
     */
    userRepository.save(user);


    /*
     * ============================================
     * 9. GENERATE + SEND OTP
     * ============================================
     *
     * PhoneVerificationService will:
     *
     * - generate the 6-digit code
     * - save it
     * - send it through SmsService
     */
    phoneVerificationService.createVerification(
            user.getPhoneNumber()
    );
}

      



        public void verifyPhone(
        String phoneNumber,
        String verificationCode
) {

    /*
     * ==========================================
     * 1. Verify the OTP
     * ==========================================
     *
     * PhoneVerificationService checks:
     *
     * - Does the code exist?
     * - Is it already used?
     * - Has it expired?
     */
    phoneVerificationService.verifyCode(
            phoneNumber,
            verificationCode
    );


    /*
     * ==========================================
     * 2. Find the user
     * ==========================================
     *
     * We need the User object because we now
     * need to activate the account.
     */
    User user =
            userRepository
                    .findByPhoneNumber(phoneNumber)
                    .orElseThrow(() ->
                            new ResourceNotFoundException(
                                    "User not found"
                            )
                    );


    /*
     * ==========================================
     * 3. Mark phone as verified
     * ==========================================
     */
    user.setPhoneVerified(true);


    /*
     * ==========================================
     * 4. Enable the account
     * ==========================================
     *
     * Before verification:
     *
     * enabled = false
     *
     * After verification:
     *
     * enabled = true
     */
    user.setEnabled(true);


    /*
     * ==========================================
     * 5. Save the user
     * ==========================================
     */
    userRepository.save(user);
}



public AuthResponse login(LoginRequest request) {

    /*
     * ==========================================
     * 1. FIND USER BY EMAIL
     * ==========================================
     *
     * We search for the account using the email
     * sent by the frontend.
     */
    User user = userRepository
            .findByEmail(request.getEmail())
            .orElseThrow(() ->
                    new RuntimeException(
                            "Invalid email or password"
                    )
            );


    /*
     * ==========================================
     * 2. CHECK ACCOUNT STATUS
     * ==========================================
     *
     * During registration:
     *
     * enabled = false
     *
     * After phone verification:
     *
     * enabled = true
     *
     * Therefore, an unverified user cannot login.
     */
    if (!user.getEnabled()) {

        throw new RuntimeException(
                "Account is not activated. Please verify your phone."
        );
    }


    /*
     * ==========================================
     * 3. CHECK PHONE VERIFICATION
     * ==========================================
     */
    if (!user.getPhoneVerified()) {

        throw new RuntimeException(
                "Phone number is not verified."
        );
    }


    /*
     * ==========================================
     * 4. CHECK PASSWORD
     * ==========================================
     *
     * IMPORTANT:
     *
     * The password in the database is encrypted
     * using BCrypt.
     *
     * We therefore use passwordEncoder.matches()
     * instead of comparing two Strings.
     *
     * Example:
     *
     * request password:
     * 123456
     *
     * database:
     * $2a$10$....
     */
    boolean passwordMatches =
            passwordEncoder.matches(
                    request.getPassword(),
                    user.getPassword()
            );


    if (!passwordMatches) {

        throw new RuntimeException(
                "Invalid email or password"
        );
    }


    /*
     * ==========================================
     * 5. GENERATE JWT
     * ==========================================
     *
     * The JwtService creates the token that
     * represents the authenticated user.
     */
    String token =
            jwtService.generateToken(
                    user.getEmail()
            );


    /*
     * ==========================================
     * 6. RETURN TOKEN
     * ==========================================
     */
    return new AuthResponse(token);
}


}


