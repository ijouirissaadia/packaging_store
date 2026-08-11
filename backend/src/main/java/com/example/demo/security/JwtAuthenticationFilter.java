package com.example.demo.security;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.core.userdetails.UserDetailsService;

/*
 * ==========================================================
 * JWT AUTHENTICATION FILTER
 * ==========================================================
 *
 * This filter runs for HTTP requests.
 *
 * Its job is to:
 *
 * 1. Look for the Authorization header.
 * 2. Extract the JWT.
 * 3. Validate the JWT.
 * 4. Find the user.
 * 5. Tell Spring Security that the user is authenticated.
 *
 */
@Component
public class JwtAuthenticationFilter
        extends OncePerRequestFilter {


    /*
     * Our JWT service.
     *
     * We use it to validate and read the JWT.
     */
    private final JwtService jwtService;


    /*
     * Spring Security needs UserDetailsService
     * to load the user from the database.
     */
    private final UserDetailsService userDetailsService;


    /*
     * Constructor injection.
     *
     * Spring will automatically inject:
     *
     * JwtService
     * UserDetailsService
     */
    public JwtAuthenticationFilter(
            JwtService jwtService,
            UserDetailsService userDetailsService
    ) {

        this.jwtService = jwtService;

        this.userDetailsService =
                userDetailsService;
    }


    /*
     * ======================================================
     * DO FILTER INTERNAL
     * ======================================================
     *
     * This method executes for every HTTP request.
     */
    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {


        /*
         * ==============================================
         * 1. GET AUTHORIZATION HEADER
         * ==============================================
         *
         * The frontend should send:
         *
         * Authorization: Bearer eyJhbGci...
         *
         */
        final String authHeader =
                request.getHeader("Authorization");


        /*
         * If there is no Authorization header,
         * we simply continue the request.
         *
         * Why?
         *
         * Because /auth/register and /auth/login
         * must be accessible without a JWT.
         */
        if (authHeader == null ||
                !authHeader.startsWith("Bearer ")) {

            filterChain.doFilter(request, response);

            return;
        }


        /*
         * ==============================================
         * 2. EXTRACT JWT
         * ==============================================
         *
         * Remove:
         *
         * "Bearer "
         *
         * and keep only the token.
         */
        String jwt =
                authHeader.substring(7);

System.out.println("JWT FOUND");
        /*
         * ==============================================
         * 3. GET USERNAME / EMAIL FROM JWT
         * ==============================================
         *
         * Our JWT contains the user's email.
         */
        // String email =
        //         jwtService.extractUsername(jwt);

String email = jwtService.extractEmail(jwt);

System.out.println("EMAIL FROM JWT = " + email);
        /*
         * ==============================================
         * 4. CHECK IF USER IS ALREADY AUTHENTICATED
         * ==============================================
         */
        if (email != null &&
                SecurityContextHolder
                        .getContext()
                        .getAuthentication() == null) {


            /*
             * ==========================================
             * 5. LOAD USER FROM DATABASE
             * ==========================================
             */
            UserDetails userDetails =
                    userDetailsService
                            .loadUserByUsername(email);

System.out.println("USER FOUND = " + userDetails.getUsername());
            /*
             * ==========================================
             * 6. VALIDATE JWT
             * ==========================================
             */
            // if (jwtService.isTokenValid(
            //         jwt,
            //         userDetails
            // )) {

boolean valid = jwtService.isTokenValid(jwt, userDetails);

System.out.println("TOKEN VALID = " + valid);

if (valid) {
                /*
                 * ======================================
                 * 7. CREATE AUTHENTICATION OBJECT
                 * ======================================
                 *
                 * This tells Spring Security:
                 *
                 * "This request belongs to this user."
                 */
                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(
                                userDetails,
                                null,
                                userDetails.getAuthorities()
                        );


                /*
                 * Add request information.
                 */
                authentication.setDetails(
                        new WebAuthenticationDetailsSource()
                                .buildDetails(request)
                );


                /*
                 * ======================================
                 * 8. STORE AUTHENTICATION
                 * ======================================
                 *
                 * Spring Security will now consider
                 * this request authenticated.
                 */
                SecurityContextHolder
                        .getContext()
                        .setAuthentication(
                                authentication
                        );

                        System.out.println("AUTHENTICATION SET");
            }
        }


        /*
         * ==============================================
         * 9. CONTINUE REQUEST
         * ==============================================
         */
        filterChain.doFilter(request, response);
    }
}