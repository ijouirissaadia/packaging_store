package com.example.demo.Services;

import com.example.demo.dto.auth.*;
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

        public AuthService(
                        UserRepository userRepository,
                        PasswordEncoder passwordEncoder,
                        JwtService jwtService,
                        RoleService roleService) {

                this.userRepository = userRepository;
                this.passwordEncoder = passwordEncoder;
                this.jwtService = jwtService;
                this.roleService = roleService;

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

               // Create a new User object
    User user = new User();

    // Copy data from the request to the User entity
    user.setFullName(request.getFullName());
    user.setEmail(request.getEmail());

    // Encrypt the password before saving it
    user.setPassword(
            passwordEncoder.encode(request.getPassword())
    );

    // Get the CUSTOMER role from the database
    Role customerRole = roleService.findByName("CUSTOMER");

    // Assign the CUSTOMER role to the user
    user.getRoles().add(customerRole);

    // Save the user in the database
    userRepository.save(user);

        }

        /*
         * Login user.
         */
        public AuthResponse login(
                        LoginRequest request) {

                User user = userRepository
                                .findByEmail(
                                                request.getEmail())
                                .orElseThrow(
                                                () -> new RuntimeException(
                                                                "User not found"));

                boolean matches = passwordEncoder.matches(
                                request.getPassword(),
                                user.getPassword());

                if (!matches) {
                        throw new RuntimeException(
                                        "Invalid password");
                }

                String token = jwtService.generateToken(
                                user.getEmail());

                return new AuthResponse(token);
        }
}
