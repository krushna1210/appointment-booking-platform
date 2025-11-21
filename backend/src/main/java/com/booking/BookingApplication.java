package com.booking;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Main Application Class for Appointment Booking Platform
 */
@SpringBootApplication
@EnableJpaAuditing
public class BookingApplication {

    public static void main(String[] args) {
        SpringApplication.run(BookingApplication.class, args);
        System.out.println("\n===========================================");
        System.out.println("Appointment Booking Platform is running!");
        System.out.println("Access the application at: http://localhost:8081");
        System.out.println("H2 Console: http://localhost:8081/h2-console");
        System.out.println("===========================================\n");
    }
}
