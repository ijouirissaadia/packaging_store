package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
// import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.example.demo.security.JwtAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity

public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // @Bean
    // public SecurityFilterChain securityFilterChain(HttpSecurity http)
    // throws Exception {

    // http
    // .csrf(csrf -> csrf.disable())

    // // .authorizeHttpRequests(auth -> auth
    // // .requestMatchers("/auth/**").permitAll()
    // // .anyRequest().authenticated()
    // // )

    // .authorizeHttpRequests(auth -> auth
    // .requestMatchers("/**").permitAll()
    // .anyRequest().authenticated()
    // )

    // .formLogin(form -> form.disable())

    // .httpBasic(Customizer.withDefaults());

    // return http.build();
    // }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            JwtAuthenticationFilter jwtAuthenticationFilter) throws Exception {

        http

                /*
                 * Disable CSRF because we are building
                 * a REST API.
                 */
                .csrf(csrf -> csrf.disable())

                /*
                 * Configure which endpoints are public.
                 */
                .authorizeHttpRequests(auth -> auth

                        /*
                         * Registration, verification and login
                         * don't require JWT.
                         */
                        .requestMatchers(
                                "/auth/**")
                        .permitAll()

                        /*
                         * Everything else requires authentication.
                         */
                        .anyRequest().authenticated())

                /*
                 * Add our JWT filter before Spring's
                 * UsernamePasswordAuthenticationFilter.
                 */
                .addFilterBefore(
                        jwtAuthenticationFilter,
                        UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}