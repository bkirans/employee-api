package com.example.employee.config;

import com.example.employee.model.AppUser;
import com.example.employee.repository.AppUserRepository;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

@Configuration
public class UserDataInitializer {

    @Bean
    CommandLineRunner initializeUsers(
            AppUserRepository repository,
            PasswordEncoder encoder,
            @Value("${app.bootstrap.hr.username:}") String hrUsername,
            @Value("${app.bootstrap.hr.password:}") String hrPassword,
            @Value("${app.bootstrap.admin.username:}") String adminUsername,
            @Value("${app.bootstrap.admin.password:}") String adminPassword) {

        return args -> {

            if (!hrUsername.isBlank()
                    && !hrPassword.isBlank()
                    && repository.findByUsername(hrUsername).isEmpty()) {

                AppUser hr = new AppUser(
                        hrUsername,
                        encoder.encode(hrPassword),
                        Set.of("HR")
                );

                repository.save(hr);
            }

            if (!adminUsername.isBlank()
                    && !adminPassword.isBlank()
                    && repository.findByUsername(adminUsername).isEmpty()) {

                AppUser admin = new AppUser(
                        adminUsername,
                        encoder.encode(adminPassword),
                        Set.of("HRADMIN")
                );

                repository.save(admin);
            }

            AppUser existingHr = repository.findByUsername(hrUsername)
        .orElseThrow();
            System.out.println("HR password matches: "
        + encoder.matches(hrPassword, existingHr.getPassword()));
        };
    }
}