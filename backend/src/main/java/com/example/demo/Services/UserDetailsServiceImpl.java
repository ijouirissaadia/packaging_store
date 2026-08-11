package com.example.demo.Services;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.demo.Models.User;
import com.example.demo.repository.UserRepository;


/*
 * ==========================================================
 * USER DETAILS SERVICE
 * ==========================================================
 *
 * This service is used by Spring Security when it needs
 * to find a user during authentication.
 *
 * For our application, the login identifier is the email.
 *
 * Example:
 *
 * Spring Security
 *       |
 *       | "Find user with this email"
 *       v
 * UserDetailsServiceImpl
 *       |
 *       v
 * UserRepository
 *       |
 *       v
 * MySQL
 *
 */
@Service
public class UserDetailsServiceImpl implements UserDetailsService {


    /*
     * Repository used to communicate with the users table.
     */
    private final UserRepository userRepository;


    /*
     * Constructor Injection.
     *
     * Spring automatically gives us an instance
     * of UserRepository.
     */
    public UserDetailsServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    /*
     * ======================================================
     * LOAD USER
     * ======================================================
     *
     * Spring Security calls this method when it needs
     * information about a user.
     *
     * The parameter is called "username" because that is
     * the name used by Spring Security.
     *
     * In OUR application, username = email.
     *
     */
    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {


        /*
         * Search for the user in the database using email.
         */
        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new UsernameNotFoundException(
                                "User not found: " + email
                        )
                );


                  /*
                 * Convert our application's User entity
                 * into Spring Security's UserDetails object.
                 *
                 * The authorities are the user's roles.
                 */
                // return org.springframework.security.core.userdetails.User
                //                 .builder()
                //                 .username(user.getEmail())
                //                 .password(user.getPassword())
                //                 .authorities(java.util.Collections.emptyList())
                //                 .build();

                

        /*
         * Our User entity already implements UserDetails.
         *
         * Therefore we don't need to create another
         * Spring Security User object.
         *
         * Our User already provides:
         *
         * - username
         * - password
         * - authorities / roles
         * - enabled status
         * - account status
         *
         */
        return user;
    }
}