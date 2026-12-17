package com.example.employee.security;

import com.example.employee.model.AppUser;
import com.example.employee.repository.AppUserRepository;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;

import org.springframework.security.core.userdetails.UsernameNotFoundException;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;

import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService(
            AppUserRepository repository) {

        return username -> {

            AppUser appUser = repository
                    .findByUsername(username)
                    .orElseThrow(() ->
                        new UsernameNotFoundException(
                            "User not found"));

            return User.withUsername(appUser.getUsername())
                    .password(appUser.getPassword())
                    .roles(appUser.getRoles()
                            .toArray(new String[0]))
                    .build();
        };
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())

            .sessionManagement(session ->
                session.sessionCreationPolicy(
                    SessionCreationPolicy.STATELESS))

            .authorizeHttpRequests(auth -> auth

                // HR and HRADMIN can read employees
                .requestMatchers(
                    org.springframework.http.HttpMethod.GET,
                    "/api/employees",
                    "/api/employees/**"
                ).hasAnyRole("HR", "HRADMIN")

                // Only HRADMIN can create
                .requestMatchers(
                    org.springframework.http.HttpMethod.POST,
                    "/api/employees/**"
                ).hasRole("HRADMIN")

                // Only HRADMIN can update
                .requestMatchers(
                    org.springframework.http.HttpMethod.PUT,
                    "/api/employees/**"
                ).hasRole("HRADMIN")

                // Only HRADMIN can delete
                .requestMatchers(
                    org.springframework.http.HttpMethod.DELETE,
                    "/api/employees/**"
                ).hasRole("HRADMIN")

                .anyRequest().denyAll()
            )

            .httpBasic(basic -> {});

        return http.build();
    }
}