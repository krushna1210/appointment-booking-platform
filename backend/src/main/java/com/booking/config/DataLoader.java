package com.booking.config;

import com.booking.entity.Service;
import com.booking.entity.ServiceProvider;
import com.booking.entity.TimeSlot;
import com.booking.entity.User;
import com.booking.enums.SlotStatus;
import com.booking.repository.ServiceProviderRepository;
import com.booking.repository.ServiceRepository;
import com.booking.repository.TimeSlotRepository;
import com.booking.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashSet;

/**
 * Data loader to populate initial sample data
 */
@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final UserRepository userRepository;
    private final ServiceProviderRepository serviceProviderRepository;
    private final ServiceRepository serviceRepository;
    private final TimeSlotRepository timeSlotRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.count() == 0) {
            loadSampleData();
        }
    }

    private void loadSampleData() {
        // Create sample service provider users
        User provider1User = User.builder()
                .username("dr_smith")
                .email("dr.smith@healthcare.com")
                .password(passwordEncoder.encode("password123"))
                .firstName("John")
                .lastName("Smith")
                .phoneNumber("555-0101")
                .roles(new HashSet<>(Arrays.asList("CUSTOMER", "SERVICE_PROVIDER")))
                .isActive(true)
                .build();
        provider1User = userRepository.save(provider1User);

        User provider2User = User.builder()
                .username("salon_maria")
                .email("maria@beautysalon.com")
                .password(passwordEncoder.encode("password123"))
                .firstName("Maria")
                .lastName("Garcia")
                .phoneNumber("555-0102")
                .roles(new HashSet<>(Arrays.asList("CUSTOMER", "SERVICE_PROVIDER")))
                .isActive(true)
                .build();
        provider2User = userRepository.save(provider2User);

        User provider3User = User.builder()
                .username("tutor_david")
                .email("david@tutoring.com")
                .password(passwordEncoder.encode("password123"))
                .firstName("David")
                .lastName("Johnson")
                .phoneNumber("555-0103")
                .roles(new HashSet<>(Arrays.asList("CUSTOMER", "SERVICE_PROVIDER")))
                .isActive(true)
                .build();
        provider3User = userRepository.save(provider3User);

        // Create service providers
        ServiceProvider provider1 = ServiceProvider.builder()
                .user(provider1User)
                .businessName("Dr. Smith Medical Clinic")
                .businessAddress("123 Healthcare Ave")
                .businessPhone("555-0101")
                .category("Healthcare")
                .description("Family medicine and general health services")
                .isVerified(true)
                .isActive(true)
                .rating(4.8)
                .totalReviews(150)
                .build();
        provider1 = serviceProviderRepository.save(provider1);

        ServiceProvider provider2 = ServiceProvider.builder()
                .user(provider2User)
                .businessName("Maria's Beauty Salon")
                .businessAddress("456 Style Street")
                .businessPhone("555-0102")
                .category("Beauty & Wellness")
                .description("Professional hair, nails, and beauty treatments")
                .isVerified(true)
                .isActive(true)
                .rating(4.9)
                .totalReviews(200)
                .build();
        provider2 = serviceProviderRepository.save(provider2);

        ServiceProvider provider3 = ServiceProvider.builder()
                .user(provider3User)
                .businessName("David's Tutoring Academy")
                .businessAddress("789 Education Blvd")
                .businessPhone("555-0103")
                .category("Education")
                .description("Math, Science, and English tutoring for all levels")
                .isVerified(true)
                .isActive(true)
                .rating(4.7)
                .totalReviews(80)
                .build();
        provider3 = serviceProviderRepository.save(provider3);

        // Create services for provider 1 (Healthcare)
        Service service1 = Service.builder()
                .provider(provider1)
                .name("General Consultation")
                .description("30-minute consultation for general health concerns")
                .price(75.0)
                .duration(30)
                .category("Healthcare")
                .isActive(true)
                .build();
        serviceRepository.save(service1);

        Service service2 = Service.builder()
                .provider(provider1)
                .name("Annual Physical Exam")
                .description("Comprehensive physical examination")
                .price(150.0)
                .duration(60)
                .category("Healthcare")
                .isActive(true)
                .build();
        serviceRepository.save(service2);

        // Create services for provider 2 (Beauty)
        Service service3 = Service.builder()
                .provider(provider2)
                .name("Haircut & Styling")
                .description("Professional haircut with styling")
                .price(50.0)
                .duration(45)
                .category("Beauty & Wellness")
                .isActive(true)
                .build();
        serviceRepository.save(service3);

        Service service4 = Service.builder()
                .provider(provider2)
                .name("Manicure & Pedicure")
                .description("Complete nail care service")
                .price(65.0)
                .duration(60)
                .category("Beauty & Wellness")
                .isActive(true)
                .build();
        serviceRepository.save(service4);

        Service service5 = Service.builder()
                .provider(provider2)
                .name("Hair Coloring")
                .description("Professional hair coloring service")
                .price(120.0)
                .duration(90)
                .category("Beauty & Wellness")
                .isActive(true)
                .build();
        serviceRepository.save(service5);

        // Create services for provider 3 (Education)
        Service service6 = Service.builder()
                .provider(provider3)
                .name("Math Tutoring")
                .description("One-on-one math tutoring session")
                .price(40.0)
                .duration(60)
                .category("Education")
                .isActive(true)
                .build();
        serviceRepository.save(service6);

        Service service7 = Service.builder()
                .provider(provider3)
                .name("Science Tutoring")
                .description("One-on-one science tutoring session")
                .price(45.0)
                .duration(60)
                .category("Education")
                .isActive(true)
                .build();
        serviceRepository.save(service7);

        // Create time slots for next 30 days
        LocalDateTime now = LocalDateTime.now();
        for (int day = 0; day < 30; day++) {
            for (int hour = 9; hour < 17; hour++) {
                LocalDateTime slotStart = now.plusDays(day).withHour(hour).withMinute(0).withSecond(0);
                LocalDateTime slotEnd = slotStart.plusHours(1);

                // Create slots for each provider
                TimeSlot slot1 = TimeSlot.builder()
                        .provider(provider1)
                        .startTime(slotStart)
                        .endTime(slotEnd)
                        .status(SlotStatus.AVAILABLE)
                        .build();
                timeSlotRepository.save(slot1);

                TimeSlot slot2 = TimeSlot.builder()
                        .provider(provider2)
                        .startTime(slotStart)
                        .endTime(slotEnd)
                        .status(SlotStatus.AVAILABLE)
                        .build();
                timeSlotRepository.save(slot2);

                TimeSlot slot3 = TimeSlot.builder()
                        .provider(provider3)
                        .startTime(slotStart)
                        .endTime(slotEnd)
                        .status(SlotStatus.AVAILABLE)
                        .build();
                timeSlotRepository.save(slot3);
            }
        }

        System.out.println("✅ Sample data loaded successfully!");
        System.out.println("   - 3 Service Providers created");
        System.out.println("   - 7 Services added");
        System.out.println("   - 720 Time Slots created (30 days)");
        System.out.println("\n📋 Sample Provider Credentials:");
        System.out.println("   Provider 1: dr_smith / password123");
        System.out.println("   Provider 2: salon_maria / password123");
        System.out.println("   Provider 3: tutor_david / password123");
    }
}
