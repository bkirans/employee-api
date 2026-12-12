package com.example.employee.repository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.core.MongoTemplate;

@Configuration
public class MongoConnectionTest {

    @Bean
    CommandLineRunner testMongoConnection(
            MongoTemplate mongoTemplate) {

        return args -> {
            try {
                String databaseName =
                        mongoTemplate.getDb().getName();

                mongoTemplate.getDb()
                        .runCommand(
                            new org.bson.Document("ping", 1)
                        );

                System.out.println(
                    "MongoDB Connection Successful!"
                );

                System.out.println(
                    "Database Name: " + databaseName
                );

            } catch (Exception e) {
                System.out.println(
                    "MongoDB Connection Failed!"
                );

                e.printStackTrace();
            }
        };
    }
}